package frc.team9449.subsystem.swerve

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.system.plant.DCMotor
import edu.wpi.first.math.system.plant.LinearSystemId
import edu.wpi.first.wpilibj.simulation.DCMotorSim
import edu.wpi.first.wpilibj.simulation.RoboRioSim
import frc.team9449.Constants.RobotConstants
import frc.team9449.Constants.SwerveDriveConstants

class SwerveIOSim(turnMotorID: Int, driveMotorID: Int) : SwerveIO {

    val turnMotor = SparkMaxSim(SparkMax(turnMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val driveMotor = SparkMaxSim(SparkMax(driveMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val turnMotorSim = DCMotorSim(
        LinearSystemId.createDCMotorSystem(
            DCMotor.getNEO(1),
            SwerveDriveConstants.TURN_MOI,
            SwerveDriveConstants.TURN_GEARING
        ),
        DCMotor.getNEO(1)
    )
    val driveMotorSim = DCMotorSim(
        LinearSystemId.createDCMotorSystem(
            DCMotor.getNEO(1),
            SwerveDriveConstants.DRIVE_MOI,
            SwerveDriveConstants.DRIVE_GEARING
        ),
        DCMotor.getNEO(1)
    )

    override fun setDriveVolt(volts: Double) {
        driveMotor.appliedOutput = volts / driveMotor.busVoltage
    }

    override fun setTurnVolt(volts: Double) {
        turnMotor.appliedOutput = volts / driveMotor.busVoltage
    }

    override fun updateInputs(inputs: SwerveIO.SwerveIOInputs) {
        inputs.velocityTurn = turnMotor.velocity
        inputs.turnVolt = turnMotor.appliedOutput * turnMotor.busVoltage
        inputs.angleTurn = Rotation2d(turnMotor.position)
        inputs.velocityDrive = driveMotor.velocity
        inputs.driveVolt = driveMotor.busVoltage * driveMotor.appliedOutput
        inputs.DistanceMeters = driveMotor.position * (Math.PI * RobotConstants.WHEEL_DIAMETER_METERS)
        driveMotorSim.inputVoltage = inputs.driveVolt
        turnMotorSim.inputVoltage = inputs.turnVolt
        driveMotorSim.update(0.02)
        turnMotorSim.update(0.02)
        driveMotor.iterate(driveMotorSim.angularVelocityRadPerSec, RoboRioSim.getVInVoltage(), 0.02)
        turnMotor.iterate(turnMotorSim.angularVelocityRadPerSec, RoboRioSim.getVInVoltage(), 0.02)
    }
}
