package frc.team9449.arm

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.ArmConstants
import org.littletonrobotics.junction.Logger
class ArmSubsystem(private val io: ArmIO) : SubsystemBase() {
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    var targetPosition: Double = 0.0
    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
        Logger.processInputs("Arm/Arm Inputs", inputs)
        Logger.recordOutput("Arm/targetPosition", targetPosition )
    }
    fun setPosition(target: Double): Command =
        runOnce{
            targetPosition = target
            io.setArmPosition(target)
        }


        }

