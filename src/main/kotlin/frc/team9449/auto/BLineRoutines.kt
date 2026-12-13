package frc.team9449.subsystem.auto

import com.ctre.phoenix6.swerve.SwerveRequest
import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import frc.robot.lib.BLine.FollowPath
import frc.robot.lib.BLine.Path
import frc.team9449.Constants
import frc.team9449.subsystem.arm.ArmSubsystem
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
        { drive.estimatedPose() },
        drive::fieldRelitiveSpeeds, // ik it's wrong but we not using it anyway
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
    }

    private fun leaveBox(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { drive.resetPose(Pose2d()) }.withShouldMirror { mirror }
        return Commands.sequence(
            builderReset.build(Path("jayden_leave_box"))
        )
    }

    private fun scorePantryAndLeave(mirror: Boolean, armPosition: Double): Command {
        val builderReset = builder.withPoseReset { drive.resetPose(Pose2d()) }.withShouldMirror { mirror }
        return Commands.sequence(
            arm.setPosition(armPosition),
            manip.setManipRollerVoltagte(Constants.ManipConstants.OUTTAKE_VOLTS),
            builderReset.build(Path("caleb_exit_pantry"))
        )
    }

    private fun scoreOvenAndLeave(mirror: Boolean): Command {
        val builderReset = builder.withPoseReset { drive.resetPose(Pose2d()) }.withShouldMirror { mirror }
        return Commands.sequence(
            arm.setPosition(Constants.ArmConstants.ARM_OVEN_POSITION),
            manip.setManipRollerVoltagte(Constants.ManipConstants.OUTTAKE_VOLTS),
            builderReset.build(Path("emily_oven"))
        )
    }

    private fun scorePantryAndStay(armPosition: Double): Command {
        return Commands.sequence(
            arm.setPosition(armPosition),
            manip.setManipRollerVoltagte(Constants.ManipConstants.OUTTAKE_VOLTS),
        )
    }

    private fun scoreOvenAndStay(): Command {
        return Commands.sequence(
            arm.setPosition(Constants.ArmConstants.ARM_OVEN_POSITION),
            manip.setManipRollerVoltagte(Constants.ManipConstants.OUTTAKE_VOLTS),
        )
    }

    fun autoChooser(chooser: LoggedDashboardChooser<Command>) {
        chooser.addDefaultOption("Do Nothing", Commands.none())
        chooser.addOption("[RED] Leave Box (no scoring)", leaveBox(true))
        chooser.addOption("[BLUE] Leave Box (no scoring)", leaveBox(false))
        chooser.addOption("[RED] Score Oven", scoreOvenAndLeave(true))
        chooser.addOption("[BLUE] Score Oven", scoreOvenAndLeave(false))
        chooser.addOption("[RED] Score Pantry (level 1)", scorePantryAndLeave(true, Constants.ArmConstants.ARM_LEVEL1_POSITION))
        chooser.addOption("[BLUE] Score Pantry (level 1)", scorePantryAndLeave(false, Constants.ArmConstants.ARM_LEVEL1_POSITION))
        chooser.addOption("[RED] Score Pantry (level 2)", scorePantryAndLeave(true, Constants.ArmConstants.ARM_LEVEL2_POSITION))
        chooser.addOption("[BLUE] Score Pantry (level 2)", scorePantryAndLeave(false, Constants.ArmConstants.ARM_LEVEL2_POSITION))
        chooser.addOption("Score Oven And Stay (doesn't move)", scoreOvenAndStay())
        chooser.addOption("Score Pantry And Stay (level 1; doesn't move)", scorePantryAndStay(Constants.ArmConstants.ARM_LEVEL1_POSITION))
    }
}
