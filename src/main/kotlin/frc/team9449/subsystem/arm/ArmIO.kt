package frc.team9449.subsystem.arm

import org.littletonrobotics.junction.AutoLog

interface ArmIO {
    @AutoLog
    open class ArmIOInputs {

        @JvmField var armVelocity: Double = 0.0

        @JvmField var armVoltage: Double = 0.0

        @JvmField var armAngle: Double = 0.0

        @JvmField var armSuppluLimit: Double = 0.0

        @JvmField var armStatorLimit: Double = 0.0
    }
    fun updateInputs(inputs: ArmIOInputs)
    fun setArmPosition(armPosition: Double)
    fun setVoltage(volts: Double)
}
