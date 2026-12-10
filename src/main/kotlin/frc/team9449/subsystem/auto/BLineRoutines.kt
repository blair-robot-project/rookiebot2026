package frc.team9449.subsystem.auto

import com.ctre.phoenix6.swerve.SwerveRequest
import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import frc.robot.lib.BLine.FollowPath
import frc.robot.lib.BLine.Path
import frc.team9449.subsystem.manip.ManipSubsystem
import frc.team9449.subsystem.swerve.SwerveSubsystem
import org.littletonrobotics.junction.Logger
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser

class BLineRoutines(private val drive: SwerveSubsystem, private val manip: ManipSubsystem, private val arm: ArmSubsystem) {
    private val rotationController = PIDController(1.0, 0.0, 1.0)
    private val translationController = PIDController(2.0, 0.0, 0.0)
    private val crosstrackController = PIDController(0.2, 0.0, 0.0)
    private val applyRobotSpeeds = SwerveRequest.ApplyRobotSpeeds()
    private val builder = FollowPath.Builder(
        drive,
        { drive.poseEstimator },
        drive::robotRelativeSpeeds,
        { speeds: ChassisSpeeds ->
            drive.setSpeeds(
                { speeds.vxMetersPerSecond },
                { speeds.vxMetersPerSecond },
                { speeds.omegaRadiansPerSecond }
            )
        },
        translationController,
        rotationController,
        crosstrackController
    ).withDefaultShouldFlip()

    fun connectToAdvantageScope() {
        FollowPath.setDoubleLoggingConsumer { value -> Logger.recordOutput(value.getFirst(), value.getSecond()) }
        FollowPath.setBooleanLoggingConsumer { value -> Logger.recordOutput(value.getFirst(), value.getSecond()) }
        FollowPath.setPoseLoggingConsumer { value -> Logger.recordOutput(value.getFirst(), value.getSecond()) }
        FollowPath.setTranslationListLoggingConsumer { value -> Logger.recordOutput(value.getFirst().toString(), value.getSecond().contentToString()) }
    }

    init {
        connectToAdvantageScope()
        registerEventTriggers()
    }
    private fun registerEventTriggers() {
        FollowPath.registerEventTrigger("manipUp", manip.upCommand())
        FollowPath.registerEventTrigger("manipDown", manip.downCommand())

        FollowPath.registerEventTrigger("liftL1", arm.level1Command())
        FollowPath.registerEventTrigger("liftL2", arm.level2Command())
        FollowPath.registerEventTrigger("liftL3", arm.level3Command())
    }

    private fun scorePantry(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { drive.resetPose(Pose2d()) }.withShouldMirror { mirror }
        return Commands.sequence(
            // set arm at pantry level 1
            manip.outtake(),
            builderReset.build(Path("caleb_exit_pantry.json"))
        )
    }
    private fun scoreOven(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { }.withShouldMirror { mirror }
        val builderRegular = builder.withShouldMirror { mirror }
        return Commands.sequence(
            // set arm at oven angle
            manip.outtake(),
            builderReset.build(Path("emily_oven.json"))
        )
    }
    private fun leaveBoxOven(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { }.withShouldMirror { mirror }
        val builderRegular = builder.withShouldMirror { mirror }
        return Commands.sequence(
            builderReset.build(Path("emily_oven.json"))
        )
    }
    private fun leaveBoxPantry(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { }.withShouldMirror { mirror }
        val builderRegular = builder.withShouldMirror { mirror }
        return Commands.sequence(
            builderReset.build(Path("caleb_exit_pantry.json"))
        )
    }
    fun autoChooser(chooser: LoggedDashboardChooser<Command>) {
        chooser.addDefaultOption("Do Nothing", Commands.none())
        chooser.addOption("Red Score Pantry", scorePantry(true))
        chooser.addOption("Blue Score Pantry", scorePantry(false))
        chooser.addOption("Red Score Oven", scoreOven(true))
        chooser.addOption("Blue Score Oven", scoreOven(false))
        chooser.addOption("Red Leave Box From Oven", leaveBoxOven(true))
        chooser.addOption("Blue Leave Box From Oven", leaveBoxOven(false))
        chooser.addOption("Red Leave Box From Pantry", leaveBoxPantry(true))
        chooser.addOption("Blue Leave Box From Pantry", leaveBoxPantry(false))
    }
}
