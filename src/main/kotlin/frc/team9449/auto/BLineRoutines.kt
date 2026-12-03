package frc.team9449.auto

import com.ctre.phoenix6.swerve.SwerveRequest
import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.Commands
import frc.robot.lib.BLine.FollowPath
import frc.robot.lib.BLine.Path
import org.littletonrobotics.junction.Logger
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser

class BLineRoutines(private val drive: DriveSubsystem, private val manip: ManipSubsystem, private val arm: ArmSubsystem) {
    private val rotationController = PIDController(1.0, 0.0, 1.0)
    private val translationController = PIDController(2.0, 0.0, 0.0)
    private val crosstrackController = PIDController(0.2, 0.0, 0.0)
    private val applyRobotSpeeds = SwerveRequest.ApplyRobotSpeeds()
    private val builder = FollowPath.Builder(
        drive,
        null, //placeholder
        null, //placeholder
        { speeds: ChassisSpeeds -> driveSubsystem.setControl(applyRobotSpeeds.withSpeeds(speeds)) },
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
    private fun twoplustwo(): Command {
        // builderReset
        // builderRegular
        return Commands.sequence(
            // align drive modules
            // score in pantry x2
            // builderReset.build(Path("Jayden1.json"))
            // start intake
            // builderRegular.build(Path("Jayden2.json"))
            // builderRegular.build(Path("Jayden3.json"))
            // stop intake
            // builderRegular.build(Path("Jayden4.json"))
            // start outtake/score in oven x2

        )
    }
    private fun scorePantryAndLeaveBox(mirror: Boolean) : Command {
        val builderReset = builder.withPoseReset {  }.withShouldMirror { mirror }
        val builderRegular = builder.withShouldMirror { mirror }
        return Commands.sequence(
            // align drive modules
            // score in pantry
            builderReset.build(Path("caleb_exit_pantry.json"))
        )
    }
    private fun scorePantryAndStayPut() : Command {
        return Commands.sequence(
            // score in pantry
        )
    }

    private fun leaveBox(mirror: Boolean) : Command {
        val builderReset = builder.withPoseReset {  }.withShouldMirror { mirror }
        val builderRegular = builder.withShouldMirror { mirror }
        return Commands.sequence(
            // align drive modules
            builderReset.build(Path("caleb_exit_pantry.json"))
        )
    }
    private fun scoreDepot(): Command {
        // builderReset
        // builderRegular
        return Commands.sequence(
            // align drive modules
            // score in oven
            builderReset.build(Path("emily_oven.json"))
        )
    }
    fun autoChooser(chooser: LoggedDashboardChooser<Command>) {
        chooser.addDefaultOption("Do Nothing", Commands.none())
        chooser.addOption("2+2", twoplustwo())
        chooser.addOption("Score 4 Oven", score4oven())
        chooser.addOption("(BLUE) Score in Pantry and Leave Box", scorePantryAndLeaveBox(false))
        chooser.addOption("(RED) Score in Pantry and Leave Box", scorePantryAndLeaveBox(true))
        chooser.addOption("(BLUE) Leave Box From Pantry Starting Point", leaveBox(false))
        chooser.addOption("(RED) Leave Box From Pantry Starting Point", leaveBox(true))
        chooser.addOption("Score in Pantry and Stay Put", scorePantryAndStayPut())
    }
}

