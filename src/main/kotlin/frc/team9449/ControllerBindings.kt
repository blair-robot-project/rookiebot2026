package frc.team9449

import edu.wpi.first.wpilibj.DriverStation
import frc.team9449.subsystem.swerve.AutoAlign

class ControllerBindings() {
    val driver = RobotContainer.driveController
    fun bindings() {
        // driver.x().onTrue(RobotContainer.manip.intake(3.0))
        // driver.y().onTrue(RobotContainer.manip.outtake(-3.0))
        // Danny Liddel said this was enough so if anything blows up you can blame him.
        RobotContainer.driveController.leftBumper().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueDepotAlliance)
            } else {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redDepotAlliance)
            }
        )
        RobotContainer.driveController.leftTrigger().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueDepotDrive)
            } else {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redDepotDrive)
            }
        )
        RobotContainer.driveController.x().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueOven)
            } else {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redOven)
            }
        )
        // RobotContainer.driveController.rightTrigger().onTrue(RobotContainer.manip.setManipRollerVoltagte(5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))
        RobotContainer.driveController.rightTrigger().whileTrue(RobotContainer.manip.setManipRollerVoltagte(-5.0))
        RobotContainer.driveController.rightBumper().whileTrue(RobotContainer.manip.setManipRollerVoltagte(5.0))
        RobotContainer.driveController.y().onTrue(RobotContainer.manip.setManipRollerVoltagte(0.0))
    }
}
