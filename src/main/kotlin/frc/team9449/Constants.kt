package frc.team9449

import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.wpilibj.RobotBase
import edu.wpi.first.apriltag.AprilTagFieldLayout
import edu.wpi.first.apriltag.AprilTagFields
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.wpilibj.Filesystem
import frc.team9449.subsystems.vision.VisionSubsystem

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants
    object FieldConstants

    val FEILD_SIZE_X: Double = 8.2296
    val FEILD_SIZE_Y: Double = 16.4592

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

    object VisionConstants{
        const val LINEAR_STD_DEV_BASELINE = 0.02
        const val ANGULAR_STD_DEV_BASELINE = 0.06
        const val LINEAR_MT2_STD_DEV_FACTOR = 0.5
        const val ANGULAR_MT2_STD_DEV_FACTOR = Double.POSITIVE_INFINITY
        const val NUM_CAMERAS = 2; //idrk
        const val CAMERA_ONE_NAME = "limelight1";
        const val CAMERA_TWO_NAME = "limelight2";
        val ROBOT_TO_CAMERA_ONE: Pose3d = Pose3d.kZero
        val ROBOT_TO_CAMERA_TWO: Pose3d = Pose3d.kZero
        val CAMERA_STD_DEV_FACTORS: DoubleArray = DoubleArray(NUM_CAMERAS){ 1.0 }
        val BUNNYBOTS_FIELD_LAYOUT: AprilTagFieldLayout =
            AprilTagFieldLayout(
                Filesystem.getDeployDirectory().absolutePath + "/Bunnybots_2026.json",
            )
    }
    object ArmConstants {
        const val ARM_KI = 0.0
        const val ARM_KD = 0.0
        const val ARM_KP = 0.0
        const val ARM_MOTOR_ID = 6
        // temp motor ID please change
    }
}



