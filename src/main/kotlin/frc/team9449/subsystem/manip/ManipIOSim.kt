package frc.team9449.subsystem.arm.Manip

import com.revrobotics.sim.SparkMaxSim
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.math.util.Units
import edu.wpi.first.wpilibj.simulation.FlywheelSim
import edu.wpi.first.wpilibj.simulation.RoboRioSim
import frc.team9449.Constants

class ManipIOSim() : ManipIOHardware() {

    private val rollerMotorSim = SparkMaxSim(manipMotor, DCMotor.getNEO(1))

    private val flywheelLinSys = LinearSystemId.createFlywheelSystem(
        DCMotor.getNEO(1),
        Constants.ManipConstants.MOI,
        Constants.ManipConstants.GEARING
    )

    private val flywheel = FlywheelSim(flywheelLinSys, DCMotor.getNEO(1))

    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        val busVoltage = RoboRioSim.getVInVoltage()
        flywheel.setInput(rollerMotorSim.appliedOutput * busVoltage)
        flywheel.update(0.02)
        rollerMotorSim.iterate(
            Units.radiansPerSecondToRotationsPerMinute(flywheel.angularVelocityRadPerSec),
            busVoltage,
            0.02
        )
        super.updateInputs(inputs)
    }
}
