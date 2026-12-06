package frc.team9449.Manip

import edu.wpi.first.math.system.LinearSystem
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.simulation.DCMotorSim
import edu.wpi.first.wpilibj.simulation.FlywheelSim
import frc.team9449.Constants
import com.revrobotics.sim.SparkMaxSim
import edu.wpi.first.math.util.Units
import edu.wpi.first.wpilibj.motorcontrol.Spark
import edu.wpi.first.wpilibj.simulation.RoboRioSim

class ManipIOSim : ManipIOHardware() {

    private val rollerMotorSim = SparkMaxSim(rollerMotor, DCMotor.getNEO(1))

    private val flywheelLinSys = LinearSystemId.createFlywheelSystem(
        DCMotor.getNEO(1),
        Constants.ManipConstants.MOI,
        Constants.ManipConstants.GEARING
    )

    private val flywheel = FlywheelSim(flywheelLinSys, DCMotor.getNEO(1))

    override fun updateInputs(inputs: ManipIO.ManipIOInputs) {
        val busVoltage = RoboRioSim.getVInVoltage()
        flywheel.setInput(rollerMotorSim.appliedOutput * busVoltage)
        flywheel.update(0.002)
        rollerMotorSim.iterate(
            Units.radiansPerSecondToRotationsPerMinute(flywheel.angularVelocityRadPerSec),
             busVoltage,
            0.002
        )
        super.updateInputs(inputs)
    }
}
