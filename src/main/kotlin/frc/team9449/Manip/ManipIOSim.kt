package frc.team9449.Manip

import edu.wpi.first.math.system.LinearSystem
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.simulation.DCMotorSim
import edu.wpi.first.wpilibj.simulation.FlywheelSim
import frc.team9449.Constants

class ManipIOSim : ManipIOHardware() {

    // Temporary IDs Please change Later
    val rollerMotorSim: DCMotorSim =
        DCMotorSim(
            LinearSystemId.createDCMotorSystem(
                DCMotor.getNEO(1),
                0.0, // Change this later
                0.0, // Change this later
            ),
            DCMotor.getNEO(1),
        )

    private val flywheelLinSys = LinearSystemId.createFlywheelSystem(
        DCMotor.getNEO(1),
        Constants.ManipConstants.MOI,
        Constants.ManipConstants.GEARING
    )

    private val flywheel = FlywheelSim(flywheelLinSys, DCMotor.getNEO(1))

    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        inputs.rollerVelo = rollerMotorSim.angularVelocityRadPerSec
        inputs.rollerVoltage = rollerMotorSim.inputVoltage
    }
}
