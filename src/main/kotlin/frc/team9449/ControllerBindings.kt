package frc.team9449

import edu.wpi.first.wpilibj.DriverStation
import frc.team9449.subsystem.swerve.AutoAlign
import kotlin.random.Random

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
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueDepotDrive).andThen(RobotContainer.arm.setPosition(0.110352))
            } else {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redDepotDrive).andThen(RobotContainer.arm.setPosition(0.110352))
            }
        )
        RobotContainer.driveController.x().onTrue(
            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueOven).andThen(RobotContainer.arm.setPosition(0.110352))
            } else {
                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redOven).andThen(RobotContainer.arm.setPosition(0.110352))
            }
        )
        // RobotContainer.driveController.rightTrigger().onTrue(RobotContainer.manip.setManipRollerVoltagte(5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))
        RobotContainer.driveController.rightTrigger().whileTrue(RobotContainer.manip.setManipRollerVoltagte(-5.0))
        RobotContainer.driveController.rightBumper().whileTrue(RobotContainer.manip.setManipRollerVoltagte(5.0))
        RobotContainer.driveController.povDown().onTrue(RobotContainer.manip.setManipRollerVoltagte(0.0))
        RobotContainer.driveController.a().onTrue(RobotContainer.arm.setPosition(Constants.ArmConstants.ARM_LEVEL1_POSITION))
        RobotContainer.driveController.b().onTrue(RobotContainer.arm.setPosition(Constants.ArmConstants.ARM_LEVEL2_POSITION))
        RobotContainer.driveController.y().onTrue(RobotContainer.arm.setPosition(Constants.ArmConstants.ARM_LEVEL3_POSITION))
        RobotContainer.driveController.x().onTrue(RobotContainer.arm.setPosition(Constants.ArmConstants.ARM_OVEN_POSITION))
        RobotContainer.driveController.y().onTrue(RobotContainer.arm.setVolts(1.0)).onFalse(RobotContainer.arm.setVolts(0.0))
        RobotContainer.driveController.a().onTrue(RobotContainer.arm.setVolts(-1.0)).onFalse(RobotContainer.arm.setVolts(0.0))
    }
}
