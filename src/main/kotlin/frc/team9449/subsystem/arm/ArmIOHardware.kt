package frc.team9449.subsystem.arm

import com.ctre.phoenix6.configs.Slot0Configs
import com.ctre.phoenix6.configs.TalonFXConfiguration
import com.ctre.phoenix6.controls.PositionVoltage
import com.ctre.phoenix6.hardware.TalonFX
import com.ctre.phoenix6.signals.GravityTypeValue
import frc.team9449.Constants
import frc.team9449.Constants.ArmConstants.ARM_GEARING
import frc.team9449.Constants.ArmConstants.ARM_MOTOR_ID
import frc.team9449.Constants.ArmConstants.ArmInverted
import frc.team9449.Constants.ArmConstants.ArmNeutralMode
import frc.team9449.Constants.ArmConstants.STATOR_LIMIT
import frc.team9449.Constants.ArmConstants.SUPPLY_LIMIT

open class ArmIOHardware() : ArmIO {

    val armMotor = TalonFX(ARM_MOTOR_ID)
    init {
        armMotor.configurator.apply(config)
        armMotor.setPosition(-0.25)
    }
    val armPositonRequests = PositionVoltage(-0.25)
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        inputs.armSuppluLimit = armMotor.supplyCurrent.valueAsDouble
        inputs.armStatorLimit = armMotor.statorCurrent.valueAsDouble
        inputs.armVelocity = armMotor.velocity.valueAsDouble
        inputs.armVoltage = armMotor.motorVoltage.valueAsDouble
        inputs.armAngle = armMotor.position.valueAsDouble
    }
    override fun setVoltage(volts: Double) {
        armMotor.setVoltage(volts)
    }

    override fun setArmPosition(armPosition: Double) {
        armMotor.setControl(armPositonRequests.withPosition(armPosition))
    }
    companion object {
        val config = TalonFXConfiguration().apply {
            CurrentLimits.apply {
                SupplyCurrentLimit = SUPPLY_LIMIT
                StatorCurrentLimit = STATOR_LIMIT
            }
            MotorOutput.apply {
                NeutralMode = ArmNeutralMode
                Inverted = ArmInverted
            }
            Feedback.apply {
                Feedback.SensorToMechanismRatio = ARM_GEARING
            }
            Slot0 =
                Slot0Configs().apply {
                    kI = Constants.ArmConstants.ARM_KI
                    kP = Constants.ArmConstants.ARM_KP
                    kD = Constants.ArmConstants.ARM_KD
//                    kS = Constants.ArmConstants.ARM_KS
//                    kV = Constants.ArmConstants.ARM_KV
//                    kG = Constants.ArmConstants.ARM_KG
//                    GravityType = GravityTypeValue.Arm_Cosine
                }
        }
    }
}
