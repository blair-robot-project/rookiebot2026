package frc.team449.subsystems.swerve

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.math.kinematics.SwerveDriveKinematics
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team449.Constants
import java.util.function.DoubleSupplier

class DriveSubsystem(
private val frontLeftIO: SwerveIO,
private val frontRightIO: SwerveIO,
private val backLeftIO: SwerveIO,
private val backRightIO: SwerveIO) : SubsystemBase() {

    val frontLeftInput = SwerveIOInputsAutoLogged()
    val frontRightInput = SwerveIOInputsAutoLogged()
    val backLeftInput = SwerveIOInputsAutoLogged()
    val backRightInput = SwerveIOInputsAutoLogged()
    val width = Constants.ROBOT_WIDTH_INCHES
    val length = Constants.ROBOT_LENGTH_INCHES
    val frontLeftLocation = Translation2d(width/2, length/2);
    val frontRightLocation = Translation2d(-width/2, length/2);
    val backLeftLocation = Translation2d(width / 2, -length / 2);
    val backRightLocation = Translation2d(-width/2, -length/2);

    private val driveControllerFL: PIDController = PIDController(0.0, 0.0, 0.0)
    private val turnControllerFL: PIDController = PIDController(0.0, 0.0, 0.0)
    private val driveControllerFR: PIDController = PIDController(0.0, 0.0, 0.0)
    private val turnControllerFR: PIDController = PIDController(0.0, 0.0, 0.0)
    private val driveControllerBL: PIDController = PIDController(0.0, 0.0, 0.0)
    private val turnControllerBL: PIDController = PIDController(0.0, 0.0, 0.0)
    private val driveControllerBR: PIDController = PIDController(0.0, 0.0, 0.0)
    private val turnControllerBR: PIDController = PIDController(0.0, 0.0, 0.0)

    val kinematics = SwerveDriveKinematics(frontLeftLocation, frontRightLocation, backLeftLocation, backRightLocation)

    init {
        driveControllerFL.enableContinuousInput(-Math.PI, Math.PI)
        turnControllerFL.enableContinuousInput(Math.PI, Math.PI)
        driveControllerFR.enableContinuousInput(Math.PI, Math.PI)
        turnControllerFR.enableContinuousInput(Math.PI, Math.PI)
        driveControllerBL.enableContinuousInput(Math.PI, Math.PI)
        turnControllerBL.enableContinuousInput(Math.PI, Math.PI)
        driveControllerBR.enableContinuousInput(Math.PI, Math.PI)
        turnControllerBR.enableContinuousInput(Math.PI, Math.PI)
        driveControllerBR.enableContinuousInput(Math.PI, Math.PI)

    }

    override fun periodic() {

    }
    fun setSpeeds(forwardSpeed: DoubleSupplier, sidewaysSpeed: DoubleSupplier, rotationSpeed: DoubleSupplier): Command =
        runOnce {
            val speeds = ChassisSpeeds(forwardSpeed.asDouble, sidewaysSpeed.asDouble, rotationSpeed.asDouble)
            val moduleStates = kinematics.toSwerveModuleStates(speeds)
        }


}