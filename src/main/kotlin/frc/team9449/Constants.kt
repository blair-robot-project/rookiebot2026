package frc.team9449

import edu.wpi.first.wpilibj.RobotBase

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants {

    }
    object VisionConstants {

    }
    object FieldConstants {

    }
}
enum class Mode {
    REAL, SIM, REPLAY
}
object ArmConstants {
    const val ARM_KI = 0.0
    const val ARM_KD = 0.0
    const val ARM_KP = 0.0
    const val ARM_MOTOR_ID = 6
    const val ARM_MOI = 6
    // temp motor ID please change
}
