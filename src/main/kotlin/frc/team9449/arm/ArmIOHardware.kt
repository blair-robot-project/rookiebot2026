package frc.team9449.arm

import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import com.revrobotics.spark.config.SparkBaseConfig
import com.revrobotics.spark.config.SparkMaxConfig
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.util.Units
import frc.team9449.ArmConstants

open class ArmIOHardware() : ArmIO {

    private val armMotor = SparkMax(ArmConstants.ARM_MOTOR_ID, SparkLowLevel.MotorType.kBrushless)
    init {
        armMotor.apply { armMotorConfig }
    }
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        val armMotorBusVolt = armMotor.busVoltage
        val armMotorDutyCycle = armMotor.appliedOutput

        inputs.armVelocity = Units.rotationsPerMinuteToRadiansPerSecond(armMotor.encoder.velocity)
        inputs.armVoltage = armMotorBusVolt * armMotorDutyCycle
        inputs.armAngle = Units.rotationsToRadians(armMotor.encoder.position)
    }

    override fun setArmVoltage(armVolt: Double) {
        armMotor.setVoltage(armVolt)
    }
    companion object {
        val armMotorConfig: SparkBaseConfig = SparkMaxConfig().idleMode(SparkBaseConfig.IdleMode.kBrake).smartCurrentLimit(40)
    }
}
