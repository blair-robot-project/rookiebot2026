package frc.team9449.arm

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.ArmConstants
import org.littletonrobotics.junction.Logger
class ArmSubsystem(private val io: ArmIO) : SubsystemBase() {
    private val armController: PIDController =
        PIDController(ArmConstants.ARM_KP, ArmConstants.ARM_KI, ArmConstants.ARM_KD)
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    private val setpoint: Double = 0.0
    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
        Logger.processInputs("Arm/Arm Inputs", inputs)
        Logger.recordOutput("Arm/setpoint", armController.setpoint)
    }
    fun setArmAngle(target: Double = setpoint): Command =
        runOnce {
            armController.setpoint = target
            io.setArmVoltage(armController.calculate(inputs.armAngle))
        }
}
