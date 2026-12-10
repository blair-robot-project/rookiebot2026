package frc.team9449.subsystem.arm

import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim
import frc.team9449.Constants.ArmConstants

class ArmIOSim : ArmIOHardware() {

    // temp motor ID please fix
    val ArmSim = SingleJointedArmSim(
        DCMotor.getKrakenX60(1),
        ArmConstants.ARM_GEARING,
        ArmConstants.ARM_MOI,
        ArmConstants.ARM_LENGTH,
        ArmConstants.ARM_MIN_ANGLE,
        ArmConstants.ARM_MAX_ANGLE,
        true,
        ArmConstants.ARM_START_ANGLE

    )
    val armMotorSim = armMotor.simState
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        super.updateInputs(inputs)
        ArmSim.setInput(armMotorSim.motorVoltage)
        ArmSim.update(0.02)
    }
}
