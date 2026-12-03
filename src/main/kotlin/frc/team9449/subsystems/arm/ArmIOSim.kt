package frc.team9449.subsystems.arm

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.system.LinearSystem
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim
import frc.team9449.ArmConstants
import frc.team9449.subsystems.arm.ArmIO
import frc.team9449.arm.ArmIOHardware
import frc.team9449.ArmConstants.ARM_MOTOR_ID

class ArmIOSim : ArmIOHardware() {

    // temp motor ID please fix
    val armMotorSim = SparkMaxSim(SparkMax(ArmConstants.ARM_MOTOR_ID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        super.updateInputs(inputs)
    }
    //MOI 1.4517
    //Gearing 0.01171875 (14:64 16:64 12:56/ Top 56:12)
    //Gearing 2  4.66
    // Gearbox dc motor
}