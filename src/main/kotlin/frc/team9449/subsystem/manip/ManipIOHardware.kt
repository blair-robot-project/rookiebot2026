package frc.team9449.subsystem.manip

import com.revrobotics.PersistMode
import com.revrobotics.ResetMode
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode
import com.revrobotics.spark.config.SparkMaxConfig
import edu.wpi.first.math.util.Units
import frc.team9449.Constants

open class ManipIOHardware() : ManipIO {
    // Temp motor ID please replace
    val rollerMotor = SparkMax(Constants.ManipConstants.ROLLER_MOTOR_ID, SparkLowLevel.MotorType.kBrushless)
    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        val manipMotorBusVolt = rollerMotor.busVoltage
        val manipMotorDutyCycle = rollerMotor.appliedOutput

        inputs.rollerVelo = Units.rotationsPerMinuteToRadiansPerSecond(rollerMotor.encoder.velocity)
        inputs.rollerVoltage = manipMotorBusVolt * manipMotorDutyCycle
    }

    companion object {
        val rollerConfig = SparkMaxConfig().apply {
            inverted(false)
            idleMode(IdleMode.kBrake)
            smartCurrentLimit(40)
        }
    }

    init {
        rollerMotor.configure(
            rollerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        )
    }

    override fun setRollerVolt(voltage: Double) {
        rollerMotor.setVoltage(voltage)
    }
}

// Hello
