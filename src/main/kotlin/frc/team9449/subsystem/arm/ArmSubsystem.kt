package frc.team9449.subsystem.arm

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import org.littletonrobotics.junction.Logger
class ArmSubsystem(private val io: ArmIO) : SubsystemBase() {
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    var targetPosition: Double = 0.0
    init {
        targetPosition = 0.0
    }
    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
        Logger.processInputs("Arm/Arm Inputs", inputs)
        Logger.recordOutput("Arm/targetPosition", targetPosition)
    }
    fun setVolts(volts: Double): Command =
        runOnce {
            io.setVoltage(volts)
        }
    fun setPosition(target: Double): Command =
        runOnce {
            targetPosition = target
            io.setArmPosition(target)
        }
}
