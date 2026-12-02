package frc.team9449.subsystem.swerve

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.system.plant.DCMotor

class SwerveIOSim(turnMotorID: Int, driveMotorID: Int) : SwerveIO {
    // this is an example of the DC moter Sim
    // Move to Constants

    val turnMotor = SparkMaxSim(SparkMax(turnMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val driveMotor = SparkMaxSim(SparkMax(driveMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))

    //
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
    }
}
