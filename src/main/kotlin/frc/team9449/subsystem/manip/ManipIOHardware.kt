package frc.team9449.subsystem.arm.Manip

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
    val manipMotor = SparkMax(Constants.ManipConstants.ROLLER_MOTOR_ID, SparkLowLevel.MotorType.kBrushless)
    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        val manipMotorBusVolt = manipMotor.busVoltage
        val manipMotorDutyCycle = manipMotor.appliedOutput

        inputs.rollerVelo = Units.rotationsPerMinuteToRadiansPerSecond(manipMotor.encoder.velocity)
        inputs.rollerVoltage = manipMotor.busVoltage * manipMotor.appliedOutput
        inputs.rollerSupplyCurrent = manipMotor.busVoltage
        inputs.rollerAppliedOut = manipMotor.appliedOutput
    }

    companion object {
        val rollerConfig = SparkMaxConfig().apply {
            inverted(true)
            idleMode(IdleMode.kBrake)
            smartCurrentLimit(40)
        }
    }

    init {
        manipMotor.configure(
            rollerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        )
    }

    override fun setRollerVolt(voltage: Double) {
        manipMotor.setVoltage(voltage)
    }
}

// Hello

// Hi :D
