package frc.team9449.subsystem.arm

import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.Constants

class ArmSubsystem(
    private val io: ArmIO
) : SubsystemBase() {
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    private val son = Constants.CURRENT_MODE
    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
    }
}
