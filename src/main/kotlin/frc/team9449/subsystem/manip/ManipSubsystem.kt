package frc.team9449.subsystem.manip

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.Constants
import frc.team9449.subsystem.arm.Manip.ManipIO
import frc.team9449.subsystem.arm.Manip.ManipIOInputsAutoLogged
import org.littletonrobotics.junction.Logger

class ManipSubsystem(private val io: ManipIO) : SubsystemBase() {
    private val inputs: ManipIOInputsAutoLogged = ManipIOInputsAutoLogged()
    private var rollerSetpoint = 0.0

    override fun periodic() {
        io.updateInputs(inputs)
        Logger.processInputs("Manip", inputs)
        Logger.recordOutput("Manip/Manip set", rollerSetpoint)
    }

    fun setManipRollerVoltagte(voltage: Double): Command =
        runOnce {
            rollerSetpoint = voltage
            io.setRollerVolt(rollerSetpoint)
        }
}
