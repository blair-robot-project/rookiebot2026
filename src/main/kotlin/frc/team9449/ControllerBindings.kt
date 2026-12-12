package frc.team9449

import frc.team9449.subsystem.manip.ManipSubsystem

class ControllerBindings(robotContainer: RobotContainer) {
    val driver = RobotContainer.driveController
    fun bindings() {
        driver.x().onTrue(RobotContainer.manip.intake(3.0))
        driver.y().onTrue(RobotContainer.manip.outtake(-3.0))
    }
}
