package frc.team9449.subsystem.swerve

import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.MathUtil.angleModulus
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.util.Units
import edu.wpi.first.wpilibj.DutyCycleEncoder
import frc.team9449.Constants.RobotConstants
import frc.team9449.Constants.SwerveDriveConstants
import frc.team9449.Robot

class SwerveIOHardware(turnID: Int, driveID: Int, turnEncoderID: Int) : SwerveIO {
    private val turnMotor = SparkMax(turnID, SparkLowLevel.MotorType.kBrushless)
    private val driveMotor = SparkMax(driveID, SparkLowLevel.MotorType.kBrushless)
    private val turnEncoder: DutyCycleEncoder
    init {
        if (turnID == 7) {
            turnEncoder = DutyCycleEncoder(turnEncoderID, 1.0, (Units.radiansToRotations(-1.35)))
        } else if (turnID == 1) {
            turnEncoder = DutyCycleEncoder(turnEncoderID, 1.0, Units.radiansToRotations(0.08))
        } else if (turnID == 5) {
            turnEncoder = DutyCycleEncoder(turnEncoderID, 1.0, Units.radiansToRotations(-0.14))
        } else {
            turnEncoder = DutyCycleEncoder(turnEncoderID, 1.0, Units.radiansToRotations(-1.33))
        }
    }

    override fun setTurnVolt(volts: Double) {
        turnMotor.setVoltage(volts)
    }
    override fun setDriveVolt(volts: Double) {
        driveMotor.setVoltage(volts)
    }

    override fun updateInputs(inputs: SwerveIO.SwerveIOInputs) {
        inputs.velocityTurn = (Units.rotationsPerMinuteToRadiansPerSecond(turnMotor.encoder.velocity)) / SwerveDriveConstants.TURN_GEARING
        inputs.turnVolt = turnMotor.appliedOutput * turnMotor.busVoltage
        inputs.angleTurn = Rotation2d(angleModulus(Units.rotationsToRadians(turnEncoder.get())))
        inputs.velocityDrive = (Units.rotationsPerMinuteToRadiansPerSecond(driveMotor.encoder.velocity)) / SwerveDriveConstants.DRIVE_GEARING
        inputs.driveVolt = driveMotor.appliedOutput * driveMotor.busVoltage
        inputs.DistanceMeters = (driveMotor.encoder.position * (Math.PI * RobotConstants.WHEEL_DIAMETER_METERS)) / SwerveDriveConstants.DRIVE_GEARING
        inputs.VelocityMperSec = ((Units.rotationsPerMinuteToRadiansPerSecond(driveMotor.encoder.velocity)) / SwerveDriveConstants.DRIVE_GEARING)*(RobotConstants.WHEEL_DIAMETER_METERS/2)
    }
}
