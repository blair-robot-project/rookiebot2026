package frc.team9449

class ControllerBindings() {
    val driver = RobotContainer.driveController
    fun bindings() {
        // driver.x().onTrue(RobotContainer.manip.intake(3.0))
        // driver.y().onTrue(RobotContainer.manip.outtake(-3.0))
        // Danny Liddel said this was enough so if anything blows up you can blame him.
//        RobotContainer.driveController.leftBumper().onTrue(
//            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueDepotAlliance)
//            } else {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redDepotAlliance)
//            }
//        )
//        RobotContainer.driveController.leftTrigger().onTrue(
//            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueDepotDrive).andThen(RobotContainer.arm.setPosition(0.110352))
//            } else {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redDepotDrive).andThen(RobotContainer.arm.setPosition(0.110352))
//            }
//        )
//        RobotContainer.driveController.x().onTrue(
//            if (DriverStation.getAlliance().orElse(DriverStation.Alliance.Red) == DriverStation.Alliance.Blue) {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.blueOven).andThen(RobotContainer.arm.setPosition(0.110352))
//            } else {
//                AutoAlign(RobotContainer.drive, Constants.AutoAlignConstants.redOven).andThen(RobotContainer.arm.setPosition(0.110352))
//            }
//        )
        // RobotContainer.driveController.rightTrigger().onTrue(RobotContainer.manip.setManipRollerVoltagte(5.0)).onFalse(RobotContainer.manip.setManipRollerVoltagte(0.0))

        RobotContainer.driveController.rightTrigger().onTrue(RobotContainer.manip.setManipRollerVoltagte(Constants.ManipConstants.INTAKE_VOLTS)).onFalse(RobotContainer.manip.setManipRollerVoltagte(Constants.ManipConstants.STOP_VOLTS))
        RobotContainer.driveController.rightBumper().onTrue(RobotContainer.manip.setManipRollerVoltagte(Constants.ManipConstants.OUTTAKE_VOLTS)).onFalse(RobotContainer.manip.setManipRollerVoltagte(Constants.ManipConstants.STOP_VOLTS))
        RobotContainer.driveController.povDown().onTrue(RobotContainer.manip.setManipRollerVoltagte(Constants.ManipConstants.STOP_VOLTS))
//        RobotContainer.driveController.a().onTrue(RobotContainer.arm.setPosition(-0.115))
//        RobotContainer.driveController.b().onTrue(RobotContainer.arm.setPosition(0.260498 - 0.25))
//        RobotContainer.driveController.y().onTrue(RobotContainer.arm.setPosition(0.328369-0.25))
//        RobotContainer.driveController.x().onTrue(RobotContainer.arm.setPosition(0.085449-0.25))
        RobotContainer.driveController.y().onTrue(RobotContainer.arm.setVolts(2.0)).onFalse(RobotContainer.arm.setVolts(Constants.ArmConstants.ARM_STOP_VOLT))
        RobotContainer.driveController.a().onTrue(RobotContainer.arm.setVolts(-0.5)).onFalse(RobotContainer.arm.setVolts(Constants.ArmConstants.ARM_STOP_VOLT))
        RobotContainer.driveController.povUp().onTrue(RobotContainer.drive.gyro())
    }
}
