package frc.team9449.Manip

import com.ctre.phoenix6.mechanisms.DifferentialMotorConstants
import com.revrobotics.sim.SparkMaxSim
import edu.wpi.first.math.system.LinearSystem
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.simulation.DCMotorSim
import edu.wpi.first.wpilibj.simulation.FlywheelSim
import frc.team9449.Constants

class ManipIOSim : ManipIOHardware() {

    // Temporary IDs Please change Later
    val manipSim = FlywheelSim(
        LinearSystemId.createFlywheelSystem(
            DCMotor.getNEO(1),
            Constants.ManipConstants.MOI,
            Constants.ManipConstants.GEARING),
        DCMotor.getNEO(1),
    )

    val rollerMotorSim = SparkMaxSim(
        rollerMotor,
        DCMotor.getNEO(1))

    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        inputs.rollerVelo = rollerMotorSim.velocity
        inputs.rollerVoltage = rollerMotorSim.appliedOutput
        manipSim.setInput(rollerMotorSim.appliedOutput)
        manipSim.update(0.02)
        super.updateInputs(inputs)
    }
}
