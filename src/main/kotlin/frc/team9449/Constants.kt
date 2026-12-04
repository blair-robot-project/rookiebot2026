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

    object ManipConstants {
        const val ROLLER_MOTOR_ID = 1
        const val INTAKE_VOLTS = 6.0
        const val OUTTAKE_VOLTS = -6.0
        const val STOP_VOLTS = 0.0
        const val MOI = 0.003
        const val GEARING = 2.0
    }

}
enum class Mode {
    REAL,SIM, REPLAY
}

