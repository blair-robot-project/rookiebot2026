package frc.team9449

import frc.team9449.arm.ArmIOHardware
import frc.team9449.arm.ArmIOSim
import frc.team9449.arm.ArmSubsystem
import frc.team9449.Manip.ManipIOHardware
import frc.team9449.Manip.ManipIOSim
import frc.team9449.Manip.ManipSubsystem


object RobotContainer{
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

    val manip: ManipSubsystem = ManipSubsystem(
        when (Constants.CURRENT_MODE) {
            Mode.REAL -> ManipIOHardware()
            Mode.SIM -> ManipIOSim()
            Mode.REPLAY -> ManipIOSim()
        },
    )
}
