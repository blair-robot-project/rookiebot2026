package frc.team9449

import com.ctre.phoenix6.signals.InvertedValue
import com.ctre.phoenix6.signals.NeutralModeValue
import edu.wpi.first.apriltag.AprilTagFieldLayout
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Rotation3d
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.math.util.Units
import edu.wpi.first.wpilibj.Filesystem
import edu.wpi.first.wpilibj.RobotBase

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants

    object FieldConstants {
        val FEILD_SIZE_X: Double = 8.2296
        val FEILD_SIZE_Y: Double = 16.4592
    }

    enum class Mode {
        REAL, SIM, REPLAY
    }
    object ArmConstants {

        const val ARM_OVEN_POSITION = 0.085449 - 0.25
        const val ARM_LEVEL1_POSITION = -0.115
        const val ARM_LEVEL2_POSITION = 0.260498 - 0.25
        const val ARM_LEVEL3_POSITION = 0.328369 - 0.25
        const val ARM_STOP_VOLT = 0.3

        const val ARM_KI = 0.0
        const val ARM_KD = 0.001
        const val ARM_KP = 13.0
        const val ARM_KS = 2.0
        const val ARM_KV = 1.5
        const val ARM_KG = 10.0
        const val ARM_MOTOR_ID = 10
        const val ARM_GEARING = 1.0 / (14.0 / 64.0 * 16.0 / 64.0 * 12.0 / 56.0)
        const val ARM_MOI = 1.4517
        const val ARM_LENGTH = 0.913
        const val SUPPLY_LIMIT = 60.0
        const val STATOR_LIMIT = 80.0
        val ArmNeutralMode = NeutralModeValue.Brake
        val ArmInverted = InvertedValue.CounterClockwise_Positive
        val ARM_MIN_ANGLE = Rotation2d(42.547).degrees
        val ARM_MAX_ANGLE = Rotation2d(113.742).degrees
        val ARM_START_ANGLE = Rotation2d(51.433).degrees
        // temp motor ID please change
    }

    object SwerveDriveConstants {

        const val TURN_KP = 1.25
        const val TURN_KI = 0.0
        const val TURN_KD = 0.06
        const val DRIVE_KP = 0.01
        const val DRIVE_KI = 0.0
        const val DRIVE_KD = 0.0006
        const val DRIVE_PID_TOLERANCE = 0.001
        const val TURN_PID_TOLERANCE = 0.001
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
    object AutoAlignConstants {
        // Red team
        val redDepotDrive = Pose2d(0.62, 1.05, Rotation2d(Units.degreesToRadians(-90.0)))
        val redOven = Pose2d(15.91, 3.15, Rotation2d(0.0))
        val redDepotAlliance = Pose2d(4.06, 0.56, Rotation2d(0.0))

        // Blue team
        val blueDepotDrive = Pose2d(15.83, 1.11, Rotation2d(Units.degreesToRadians(90.0)))
        val blueOven = Pose2d(0.73, 3.12, Rotation2d(0.0))
        val blueDepotAlliance = Pose2d(12.45, 0.54, Rotation2d(0.0))
    }

    object RobotConstants {
        const val ROBOT_WIDTH = 0.7493
        const val ROBOT_LENGTH = 0.7493
        const val WHEEL_DIAMETER_METERS = 0.10033
        const val MAX_LINEAR_SPEED = 24.0 // if breaks its dannys fault
        const val MAX_ROTATIONAL_SPEED = 16.0
    }

    object ManipConstants {
        const val ROLLER_MOTOR_ID = 9
        const val INTAKE_VOLTS = -12.0
        const val OUTTAKE_VOLTS = 10.0
        const val STOP_VOLTS = 0.0
        const val MOI = 0.0030107452
        const val GEARING = (36.0 / 18.0) * 5
    }

    object VisionConstants {
        const val LINEAR_STD_DEV_BASELINE = 0.02
        const val ANGULAR_STD_DEV_BASELINE = 0.06
        const val LINEAR_MT2_STD_DEV_FACTOR = 0.5
        const val ANGULAR_MT2_STD_DEV_FACTOR = Double.POSITIVE_INFINITY
        const val NUM_CAMERAS = 2; // idrk
        const val CAMERA_ONE_NAME = "limelight_front"
        const val CAMERA_TWO_NAME = "limelight_back"
        val ROBOT_TO_CAMERA_ONE: Pose3d = Pose3d(-0.0550558208, -0.2099818, 0.415488374, Rotation3d(0.0,0.0,-0.436332))
        val ROBOT_TO_CAMERA_TWO: Pose3d = Pose3d(-0.2447149792, -0.2093661548, 0.4161028, Rotation3d(0.0, 0.0, 0.436332))
        // 0.0550558208 back, 0.415488374 up, 0.2099818 left, 25 deg
        // 0.2447149792 back, 0.4161028 up, 0.2093661548 left, 25 deg
        val CAMERA_STD_DEV_FACTORS: DoubleArray = DoubleArray(NUM_CAMERAS) { 1.0 }
        val BUNNYBOTS_FIELD_LAYOUT: AprilTagFieldLayout =
            AprilTagFieldLayout(
                Filesystem.getDeployDirectory().absolutePath + "/Bunnybots_2026.json",
            )
    }
}
