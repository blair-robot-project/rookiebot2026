package frc.team9449.subsystem.swerve

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import com.studica.frc.AHRS
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.system.plant.DCMotor
import frc.team9449.RobotConstants

class SwerveIOSim(turnMotorID: Int, driveMotorID: Int) : SwerveIO {

    val turnMotor = SparkMaxSim(SparkMax(turnMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val driveMotor = SparkMaxSim(SparkMax(driveMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val gyroSim = AHRS(AHRS.NavXComType.kMXP_UART, AHRS.NavXUpdateRate.k50Hz)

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
        inputs.gyroRotation = gyroSim.rotation2d
        inputs.DistanceMeters = driveMotor.position * (Math.PI * (RobotConstants.WHEEL_DIAMETER_METERS / 2))
    }
}
