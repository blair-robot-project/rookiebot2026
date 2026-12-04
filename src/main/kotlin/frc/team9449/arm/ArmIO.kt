package frc.team9449.arm

import edu.wpi.first.math.geometry.Rotation2d
import org.littletonrobotics.junction.AutoLog

interface ArmIO {
    @AutoLog
    open class ArmIOInputs {

        @JvmField var armVelocity: Double = 0.0

        @JvmField var armVoltage: Double = 0.0

        @JvmField var armAngle: Double = 0.0
    }
    fun updateInputs(inputs: ArmIOInputs)
    fun setArmVoltage(armVolt: Double)
}
