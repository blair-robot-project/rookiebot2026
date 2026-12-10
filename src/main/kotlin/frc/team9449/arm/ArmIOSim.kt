package frc.team9449.arm

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.wpilibj.simulation.RoboRioSim
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim
import frc.team9449.ArmConstants
import frc.team9449.ArmConstants.ARM_MOTOR_ID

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
