package frc.team9449

import frc.team9449.Manip.ManipIOHardware
import frc.team9449.Manip.ManipIOSim
import frc.team9449.Manip.ManipSubsystem

class Robot
val manip: ManipSubsystem = ManipSubsystem(
    when (Constants.CURRENT_MODE){
        Mode.REAL -> {
            ManipIOHardware()
        }
        Mode.SIM -> {
            ManipIOSim()
        }
        Mode.REPLAY -> {
            ManipIOSim()
        }
    }
)