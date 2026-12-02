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
    REAL,SIM, REPLAY
}
    object ManipConstants {
        val ROLLER_MOTOR_ID = 1
}
