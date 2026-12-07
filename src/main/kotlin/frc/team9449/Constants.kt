package frc.team9449

import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.wpilibj.RobotBase

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants{
    }
    object VisionConstants{
    }
    object FieldConstants{
    }

    enum class Mode {
        REAL,
        SIM,
        REPLAY
    }

    object SwerveDriveConstants {

        const val TURN_KP = 100.0
        const val TURN_KI = 0.0
        const val TURN_KD = 0.06
        const val DRIVE_KP = 100.0
        const val DRIVE_KI = 0.0
        const val DRIVE_KD = 0.0006
        const val DRIVE_PID_TOLERANCE = 0.1
        const val TURN_PID_TOLERANCE = 0.1
        val INITIAL_POSE = Pose2d(Translation2d(3.0, 3.0), Rotation2d(3.0))
        const val DRIVE_MOI = 0.01
        const val TURN_MOI = 0.01
        const val DRIVE_GEARING = 6.12
        const val TURN_GEARING = 150.0 / 7.0

        // Constants for Auto align
        const val X_PID_TOL = 0.1
        const val Y_PID_TOL = 0.1
        const val HEADING_PID_TOL = 0.1
        const val X_PID_KP = 2.0
        const val X_PID_KI = 0.1
        const val X_PID_KD = 0.1
        const val Y_PID_KP = 2.0
        const val Y_PID_KI = 0.1
        const val Y_PID_KD = 0.1
        const val HEADING_PID_KP = 2.0
        const val HEADING_PID_KI = 0.1
        const val HEADING_PID_KD = 0.1
    }

    object RobotConstants {
        const val ROBOT_WIDTH = 0.7493
        const val ROBOT_LENGTH = 0.7493
        const val WHEEL_DIAMETER_METERS = 0.10033
        const val MAX_LINEAR_SPEED = 4.0
        const val MAX_ROTATIONAL_SPEED = 2.0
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
