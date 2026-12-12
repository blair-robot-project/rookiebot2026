package frc.team9449.subsystem.arm.Manip
import org.littletonrobotics.junction.AutoLog

interface ManipIO {
    @AutoLog
    open class ManipIOInputs {
        @JvmField var rollerVoltage = 0.0

        @JvmField var rollerVelo = 0.0 // rad per sec

        @JvmField var rollerSupplyCurrent = 0.0

        @JvmField var rollerAppliedOut = 0.0
    }
    fun updateInputs(inputs: ManipIOInputs) {}
    fun setRollerVolt(voltage: Double)
}
