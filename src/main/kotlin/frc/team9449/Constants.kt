package frc.team9449

import com.ctre.phoenix6.signals.InvertedValue
import com.ctre.phoenix6.signals.NeutralModeValue
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.wpilibj.RobotBase

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants
    object VisionConstants
    object FieldConstants
}
enum class Mode {
    REAL, SIM, REPLAY
}
object ArmConstants {
    const val ARM_KI = 0.0
    const val ARM_KD = 2.055
    const val ARM_KP = 5.947
    const val ARM_MOTOR_ID = 9
    const val ARM_GEARING = 12.0/56.0
    const val ARM_MOI = 1.4517
    const val ARM_LENGTH = 0.913
    const val SUPPLY_LIMIT = 40.0
    const val STATOR_LIMIT = 80.0
    val ArmNeutralMode = NeutralModeValue.Brake
    val ArmInverted = InvertedValue.CounterClockwise_Positive
    val ARM_MIN_ANGLE = Rotation2d(42.547).degrees
    val ARM_MAX_ANGLE = Rotation2d(113.742).degrees
    val ARM_START_ANGLE = Rotation2d(51.433).degrees
    // temp motor ID please change
}
