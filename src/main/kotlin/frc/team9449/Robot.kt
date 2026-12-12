package frc.team9449
import edu.wpi.first.hal.FRCNetComm
import edu.wpi.first.hal.HAL
import edu.wpi.first.math.MathUtil
import edu.wpi.first.wpilibj.DriverStation
import edu.wpi.first.wpilibj2.command.CommandScheduler
import frc.team9449.subsystem.swerve.AutoAlign
import org.littletonrobotics.junction.LoggedRobot
import org.littletonrobotics.junction.Logger
import org.littletonrobotics.junction.networktables.NT4Publisher

class Robot : LoggedRobot() {
    // I was told just override "all of the functions and leave them blank" but I don't know what the functions are so I only put the one that I know in. I also don't know what to put in the teleopPeriodic function.
    override fun teleopPeriodic() {
        // Danny Liddel said this was enough so if anything blows up you can blame him.
        RobotContainer.driveController.leftBumper().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.blueDepotAlliance)
            } else {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.redDepotAlliance)
            }
        )
        RobotContainer.driveController.leftTrigger().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.blueDepotDrive)
            } else {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.redDepotDrive)
            }
        )
        RobotContainer.driveController.x().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.blueOven)
            } else {
                AutoAlign(robotContainer.drive, Constants.AutoAlignConstants.redOven)
            }
        )
        // RobotContainer.driveController.rightTrigger().onTrue(RobotContainer.manip.setManipRollerVoltagte(5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))
        RobotContainer.driveController.rightTrigger().whileTrue(RobotContainer.manip.setManipRollerVoltagte(-5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))
        RobotContainer.driveController.rightBumper().whileTrue(RobotContainer.manip.setManipRollerVoltagte(5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))
    }
    override fun teleopInit() {
        // Same again, blame Danny
    }
    override fun autonomousPeriodic() {
        // Ditto
    }

    // I was also told to do the rest of the functions so here we are??? I'm lost :|
    override fun robotPeriodic() {
        CommandScheduler.getInstance().run()
    }
    override fun autonomousInit() {}
    private val robotContainer = RobotContainer
    init {
        HAL.report(FRCNetComm.tResourceType.kResourceType_Language, FRCNetComm.tInstances.kLanguage_Kotlin)
        Logger.addDataReceiver(NT4Publisher())
        Logger.start()
    }
    override fun robotInit() {
        ControllerBindings(
            robotContainer
        ).bindings()
        robotContainer.drive.defaultCommand = robotContainer.drive.setSpeeds(
            { MathUtil.applyDeadband(-robotContainer.driveController.leftY, 0.2) },
            { MathUtil.applyDeadband(-robotContainer.driveController.leftX, 0.2) },
            { MathUtil.applyDeadband(robotContainer.driveController.rightX, 0.2) }
        )
    }
}
