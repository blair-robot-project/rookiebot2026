package frc.team9449.subsystem.swerve

import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.util.Units
import frc.team9449.Constants.RobotConstants

class SwerveIOHardware(turnID: Int, driveID: Int) : SwerveIO {
    private val turnMotor = SparkMax(turnID, SparkLowLevel.MotorType.kBrushless)
    private val driveMotor = SparkMax(driveID, SparkLowLevel.MotorType.kBrushless)
    override fun setTurnVolt(volts: Double) {
        turnMotor.setVoltage(volts)
    }
    override fun setDriveVolt(volts: Double) {
        driveMotor.setVoltage(volts)
    }

    override fun updateInputs(inputs: SwerveIO.SwerveIOInputs) {
        inputs.velocityTurn = Units.rotationsPerMinuteToRadiansPerSecond(turnMotor.encoder.velocity)
        inputs.turnVolt = turnMotor.appliedOutput * turnMotor.busVoltage
        inputs.angleTurn = Rotation2d(Units.rotationsToRadians(turnMotor.encoder.position))
        inputs.velocityDrive = Units.rotationsPerMinuteToRadiansPerSecond(driveMotor.encoder.velocity)
        inputs.driveVolt = driveMotor.appliedOutput * driveMotor.busVoltage
        inputs.DistanceMeters = driveMotor.encoder.position * (Math.PI * RobotConstants.WHEEL_DIAMETER_METERS)
    }
}
