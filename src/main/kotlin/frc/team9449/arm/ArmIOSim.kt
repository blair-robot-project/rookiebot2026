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
        DCMotor.getNEO(1),
        ArmConstants.ARM_GEARING,
        ArmConstants.ARM_MOI,
        ArmConstants.ARM_LENGTH,
        ArmConstants.ARM_MIN_ANGLE,
        ArmConstants.ARM_MAX_ANGLE,
        true,
        ArmConstants.ARM_START_ANGLE

    )
    val armMotorSim = SparkMaxSim(SparkMax(ArmConstants.ARM_MOTOR_ID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        super.updateInputs(inputs)
        ArmSim.setInput(armMotorSim.appliedOutput * RoboRioSim.getVInVoltage())
        ArmSim.update(0.02)
        armMotorSim.iterate(ArmSim.velocityRadPerSec, RoboRioSim.getVInVoltage(), 0.02)
    }
    // MOI 1.4517
    // Gearing 0.01171875 (14:64 16:64 12:56/ Top 56:12)
    // Gearing 2  4.66
    // Gearbox dc motor
}
