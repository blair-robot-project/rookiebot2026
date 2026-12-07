package frc.team9449

import edu.wpi.first.apriltag.AprilTagFieldLayout
import edu.wpi.first.apriltag.AprilTagFields
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.wpilibj.Filesystem
import edu.wpi.first.wpilibj.RobotBase
import frc.team9449.subsystems.vision.VisionSubsystem

object Constants {

    enum class Mode {
        REAL,
        SIM,
        REPLAY
    }
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants
    object FieldConstants
    val FEILD_SIZE_X: Double = 8.2296
    val FEILD_SIZE_Y: Double = 16.4592
}
enum class Mode {
    REAL, SIM, REPLAY
}
object ArmConstants {
    const val ARM_KI = 0.0
    const val ARM_KD = 0.0
    const val ARM_KP = 0.0
    const val ARM_MOTOR_ID = 6
    // temp motor ID please change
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


