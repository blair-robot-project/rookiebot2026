package frc.team9449

import edu.wpi.first.wpilibj2.command.button.CommandXboxController

class ControllerBindings (robotContainer: RobotContainer) {
    val driverController: CommandXboxController=CommandXboxController(0)
    val operatorController: CommandXboxController=CommandXboxController(1)
}
