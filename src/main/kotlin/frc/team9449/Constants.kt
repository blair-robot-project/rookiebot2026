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

    object ManipConstants {
        val ROLLER_MOTOR_ID = 1
        val INTAKE_VOLTS = 6.0
        val OUTTAKE_VOLTS = -6.0
        val STOP_VOLTS = 0.0
        val MOI = 0.0030107452
        val GEARING = 36.0 / 18.0
    }

    enum class Mode {
        REAL, SIM, REPLAY
    }
    object ArmConstants {
        const val ARM_KI = 0.0
        const val ARM_KD = 0.055
        const val ARM_KP = 0.1
        const val ARM_KS = 0.0
        const val ARM_KV = 0.12
        const val ARM_KG = 1.0
        const val ARM_MOTOR_ID = 10
        const val ARM_GEARING = 1.0/(14.0/64.0 * 16.0/64.0 * 12.0 / 56.0)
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
}
