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
        val ROLLER_MOTOR_ID = 1
        val INTAKE_VOLTS = 6.0
        val OUTTAKE_VOLTS = -6.0
        val STOP_VOLTS = 0.0
        val MOI = 0.0030107452
        val GEARING = 36.0 / 18.0
    }

}
enum class Mode {
    REAL,SIM, REPLAY
}

