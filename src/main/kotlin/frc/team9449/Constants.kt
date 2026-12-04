package frc.team9449

import edu.wpi.first.math.geometry.Rotation2d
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
    const val ARM_GEARING = 0.01171875
    const val ARM_MOI = 1.4517
    const val ARM_LENGTH = 0.1
    const val ARM_DISTANCE = 0.1
    val ARM_MIN_ANGLE = Rotation2d(0.01).degrees
    val ARM_MAX_ANGLE = Rotation2d(0.1).degrees
    val ARM_START_ANGLE = Rotation2d(0.01).degrees
    // temp motor ID please change
}
