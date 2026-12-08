package frc.team9449

import frc.team9449.arm.ArmIOHardware
import frc.team9449.arm.ArmIOSim
import frc.team9449.arm.ArmSubsystem

object RobotContainer
val arm: ArmSubsystem = ArmSubsystem(
    when (Constants.CURRENT_MODE) {
        Mode.REAL -> {
            ArmIOHardware()
        }
        Mode.SIM -> {
            ArmIOSim()
        }
        Mode.REPLAY -> {
            ArmIOSim()
        }
    }
)
