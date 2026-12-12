package frc.team9449

import edu.wpi.first.wpilibj2.command.button.CommandXboxController
import frc.team9449.arm.ArmIOHardware
import frc.team9449.arm.ArmIOSim
import frc.team9449.arm.ArmSubsystem

object RobotContainer {
    val operatorController: CommandXboxController = CommandXboxController(0)
    val arm: ArmSubsystem = ArmSubsystem(
        when (Constants.CURRENT_MODE) {
            Constants.Mode.REAL -> {
                ArmIOHardware()
            }
            Constants.Mode.SIM -> {
                ArmIOSim()
            }
            Constants.Mode.REPLAY -> {
                ArmIOSim()
            }
        }
    )
}
