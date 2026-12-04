package frc.team9449

import edu.wpi.first.apriltag.AprilTagFieldLayout
import edu.wpi.first.apriltag.AprilTagFields
import edu.wpi.first.wpilibj.RobotBase

object Constants {

    enum class Mode {
        REAL,
        SIM,
        REPLAY
    }
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants
    object VisionConstants {
        val REBUILT_FIELD_LAYOUT: AprilTagFieldLayout = AprilTagFieldLayout.loadField(AprilTagFields.k2026RebuiltWelded)
    }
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
