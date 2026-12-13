package frc.team9449.subsystem.swerve

import com.studica.frc.AHRS
import edu.wpi.first.math.Matrix
import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.geometry.Translation2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.math.kinematics.SwerveDriveKinematics
import edu.wpi.first.math.kinematics.SwerveModulePosition
import edu.wpi.first.math.kinematics.SwerveModuleState
import edu.wpi.first.math.numbers.N1
import edu.wpi.first.math.numbers.N3
import edu.wpi.first.units.Units.DegreesPerSecond
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.Constants.RobotConstants
import frc.team9449.Constants.SwerveDriveConstants
import limelight.networktables.AngularVelocity3d
import org.littletonrobotics.junction.Logger
import java.util.function.DoubleSupplier

// Make a DriveSubsystem class with four ModuleIO's as parameters.
class SwerveSubsystem(
    private val flIO: SwerveIO,
    private val frIO: SwerveIO,
    private val blIO: SwerveIO,
    private val brIO: SwerveIO
) : SubsystemBase() {

    // When you initialize the class, make 4 ModuleIOInputsAutoLogged.
    private val inputsFL: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val inputsFR: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val inputsBL: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val inputsBR: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val gyro = AHRS(AHRS.NavXComType.kMXP_SPI, AHRS.NavXUpdateRate.k50Hz)

    // see location of each wheel from Center of the car.
    val flLocation = Translation2d(RobotConstants.ROBOT_LENGTH / 2, RobotConstants.ROBOT_WIDTH / 2)
    val frLocation = Translation2d(RobotConstants.ROBOT_LENGTH / 2, -RobotConstants.ROBOT_WIDTH / 2)
    val blLocation = Translation2d(-RobotConstants.ROBOT_LENGTH / 2, RobotConstants.ROBOT_WIDTH / 2)
    val brLocation = Translation2d(-RobotConstants.ROBOT_LENGTH / 2, -RobotConstants.ROBOT_WIDTH / 2)

    // enter kinematics
    val kinematics = SwerveDriveKinematics(
        flLocation,
        frLocation,
        blLocation,
        brLocation
    )

    val swerveModulePositionFl = SwerveModulePosition(inputsFL.DistanceMeters, inputsFL.angleTurn)
    val swerveModulePositionFr = SwerveModulePosition(inputsFR.DistanceMeters, inputsFR.angleTurn)
    val swerveModulePositionBl = SwerveModulePosition(inputsBL.DistanceMeters, inputsBL.angleTurn)
    val swerveModulePositionBr = SwerveModulePosition(inputsBR.DistanceMeters, inputsBR.angleTurn)

    private val poseEstimator = SwerveDrivePoseEstimator(
        kinematics,
        Rotation2d.fromDegrees(gyro.yaw.toDouble()),
        arrayOf(swerveModulePositionFl, swerveModulePositionFr, swerveModulePositionBl, swerveModulePositionBr),
        SwerveDriveConstants.INITIAL_POSE
    )

    val flDrive: PIDController = PIDController(SwerveDriveConstants.DRIVE_KP, SwerveDriveConstants.DRIVE_KI, SwerveDriveConstants.DRIVE_KD)
    val frDrive: PIDController = PIDController(SwerveDriveConstants.DRIVE_KP, SwerveDriveConstants.DRIVE_KI, SwerveDriveConstants.DRIVE_KD)
    val blDrive: PIDController = PIDController(SwerveDriveConstants.DRIVE_KP, SwerveDriveConstants.DRIVE_KI, SwerveDriveConstants.DRIVE_KD)
    val brDrive: PIDController = PIDController(SwerveDriveConstants.DRIVE_KP, SwerveDriveConstants.DRIVE_KI, SwerveDriveConstants.DRIVE_KD)
    val flTurn: PIDController = PIDController(SwerveDriveConstants.TURN_KP, SwerveDriveConstants.TURN_KI, SwerveDriveConstants.TURN_KD)
    val frTurn: PIDController = PIDController(SwerveDriveConstants.TURN_KP, SwerveDriveConstants.TURN_KI, SwerveDriveConstants.TURN_KD)
    val blTurn: PIDController = PIDController(SwerveDriveConstants.TURN_KP, SwerveDriveConstants.TURN_KI, SwerveDriveConstants.TURN_KD)
    val brTurn: PIDController = PIDController(SwerveDriveConstants.TURN_KP, SwerveDriveConstants.TURN_KI, SwerveDriveConstants.TURN_KD)

    init {
        flTurn.enableContinuousInput(-Math.PI, Math.PI)
        flTurn.setTolerance(SwerveDriveConstants.TURN_PID_TOLERANCE)
        frTurn.enableContinuousInput(-Math.PI, Math.PI)
        frTurn.setTolerance(SwerveDriveConstants.TURN_PID_TOLERANCE)
        blTurn.enableContinuousInput(-Math.PI, Math.PI)
        blTurn.setTolerance(SwerveDriveConstants.TURN_PID_TOLERANCE)
        brTurn.enableContinuousInput(-Math.PI, Math.PI)
        brTurn.setTolerance(SwerveDriveConstants.TURN_PID_TOLERANCE)

        flTurn.setSetpoint(0.0)
        frTurn.setSetpoint(0.0)
        blTurn.setSetpoint(0.0)
        brTurn.setSetpoint(0.0)

        flDrive.setTolerance(SwerveDriveConstants.DRIVE_PID_TOLERANCE)
        frDrive.setTolerance(SwerveDriveConstants.DRIVE_PID_TOLERANCE)
        blDrive.setTolerance(SwerveDriveConstants.DRIVE_PID_TOLERANCE)
        brDrive.setTolerance(SwerveDriveConstants.DRIVE_PID_TOLERANCE)
    }
    fun poseEstimatorAddVision(pose: Pose2d, timestamp: Double, stdDevs: Matrix<N3, N1>) {
        poseEstimator.addVisionMeasurement(pose, timestamp, stdDevs)
    }
    fun resetPose(pose: Pose2d) {
        poseEstimator.resetPose(pose)
    }

    fun getAngularVelocity(): AngularVelocity3d {
        return AngularVelocity3d(
            DegreesPerSecond.of(gyro.rawAccelX.toDouble()),
            DegreesPerSecond.of(gyro.rawAccelY.toDouble()),
            DegreesPerSecond.of(
                gyro.rawAccelZ.toDouble()
            )
        )
    }

    override fun periodic() {
        flIO.updateInputs(inputsFL)
        frIO.updateInputs(inputsFR)
        blIO.updateInputs(inputsBL)
        brIO.updateInputs(inputsBR)

        Logger.processInputs("Swerve/SwerveFL", inputsFL)
        Logger.processInputs("Swerve/SwerveFR", inputsFR)
        Logger.processInputs("Swerve/SwerveBL", inputsBL)
        Logger.processInputs("Swerve/SwerveBR", inputsBR)
        Logger.recordOutput("Swerve/GyroRotation", Rotation2d.fromDegrees(gyro.yaw.toDouble()))
        Logger.recordOutput("Swerve/GyroDeg",gyro.yaw)
        Logger.recordOutput("Swerve/GyroConnected", gyro.isConnected)
        Logger.recordOutput("Swerve/GyroCalibrating", gyro.isCalibrating)
        Logger.recordOutput("Swerve/TurnSetpointFR", frTurn.setpoint)
        Logger.recordOutput("Swerve/TurnSetpointFL", flTurn.setpoint)
        Logger.recordOutput("Swerve/TurnSetpointBL", blTurn.setpoint)
        Logger.recordOutput("Swerve/TurnSetpointBR", brTurn.setpoint)
        Logger.recordOutput("Swerve/VelocitySetpointBR", brDrive.setpoint)
        Logger.recordOutput("Swerve/VelocitySetpointBL", blDrive.setpoint)
        Logger.recordOutput("Swerve/VelocitySetpointFR", frDrive.setpoint)
        Logger.recordOutput("Swerve/VelocitySetpointFL", flDrive.setpoint)

        val flDriveVolt = flDrive.calculate(inputsFL.velocityDrive)
        val frDriveVolt = frDrive.calculate(inputsFR.velocityDrive)
        val blDriveVolt = blDrive.calculate(inputsBL.velocityDrive)
        val brDriveVolt = brDrive.calculate(inputsBR.velocityDrive)

        flIO.setDriveVolt(flDriveVolt)
        frIO.setDriveVolt(frDriveVolt)
        blIO.setDriveVolt(blDriveVolt)
        brIO.setDriveVolt(brDriveVolt)

        val flTurnVolt = flTurn.calculate(inputsFL.angleTurn.radians)
        val frTurnVolt = frTurn.calculate(inputsFR.angleTurn.radians)
        val blTurnVolt = blTurn.calculate(inputsBL.angleTurn.radians)
        val brTurnVolt = brTurn.calculate(inputsBR.angleTurn.radians)

        flIO.setTurnVolt(flTurnVolt)
        frIO.setTurnVolt(frTurnVolt)
        blIO.setTurnVolt(blTurnVolt)
        brIO.setTurnVolt(brTurnVolt)

        val swerveModulePositionFlUpdate = SwerveModulePosition(inputsFL.DistanceMeters, inputsFL.angleTurn)
        val swerveModulePositionFrUpdate = SwerveModulePosition(inputsFR.DistanceMeters, inputsFR.angleTurn)
        val swerveModulePositionBlUpdate = SwerveModulePosition(inputsBL.DistanceMeters, inputsBL.angleTurn)
        val swerveModulePositionBrUpdate = SwerveModulePosition(inputsBR.DistanceMeters, inputsBR.angleTurn)

        poseEstimator.update(gyro.rotation2d, arrayOf(swerveModulePositionFlUpdate, swerveModulePositionFrUpdate, swerveModulePositionBlUpdate, swerveModulePositionBrUpdate))
        Logger.recordOutput("Swerve/Estimated Pose", poseEstimator.estimatedPosition)
        Logger.recordOutput("Swerve/pose", fieldRelitiveSpeeds)
    }
    fun estimatedPose(): Pose2d {
        return poseEstimator.estimatedPosition
    }

    var fieldRelitiveSpeeds: ChassisSpeeds = ChassisSpeeds.fromRobotRelativeSpeeds(
        0.0,
        0.0,
        0.0,
        Rotation2d.fromDegrees(gyro.yaw.toDouble())
    )

    var robotRelativeSpeeds: ChassisSpeeds = ChassisSpeeds.fromFieldRelativeSpeeds(        0.0,
    0.0,
    0.0,
    Rotation2d.fromDegrees(gyro.yaw.toDouble())
    )


    fun gyro(): Command = runOnce {
        gyro.zeroYaw()
    }

    // Make a command to set the speeds of the modules with parameters for the forward speed, sideways speed, and rotation speed, all as DoubleSuppliers.
    fun setSpeeds(
        forward: DoubleSupplier,
        sideways: DoubleSupplier,
        rotation: DoubleSupplier
    ): Command =
        run {
            val driveForward = forward.asDouble * RobotConstants.MAX_LINEAR_SPEED
            val driveSideways = sideways.asDouble * RobotConstants.MAX_LINEAR_SPEED
            val driveRotation = -rotation.asDouble * RobotConstants.MAX_ROTATIONAL_SPEED
            fieldRelitiveSpeeds = ChassisSpeeds.fromRobotRelativeSpeeds(
                driveForward,
                driveSideways,
                driveRotation,
                Rotation2d.fromDegrees(gyro.yaw.toDouble())
            )
            robotRelativeSpeeds = ChassisSpeeds.fromFieldRelativeSpeeds(fieldRelitiveSpeeds, Rotation2d.fromDegrees(gyro.yaw.toDouble()))


            // Use the kinematics calculator to convert this to module states.
//            val speeds = ChassisSpeeds(
//                driveForward,
//                driveSideways,
//                driveRotation
//            )
            val speeds = fieldRelitiveSpeeds
            val moduleStates = kinematics.toSwerveModuleStates(speeds)

            val flOptimized = SwerveModuleState.optimize(moduleStates[0], (inputsFL.angleTurn))
            val flVelocity = flOptimized.speedMetersPerSecond * 2 / RobotConstants.WHEEL_DIAMETER_METERS
            val flAngle = flOptimized.angle.radians

            val frOptimized = SwerveModuleState.optimize(moduleStates[1], (inputsFR.angleTurn))
            val frVelocity = frOptimized.speedMetersPerSecond * 2 / RobotConstants.WHEEL_DIAMETER_METERS
            val frAngle = frOptimized.angle.radians

            val blOptimized = SwerveModuleState.optimize(moduleStates[2], (inputsBL.angleTurn))
            val blVelocity = blOptimized.speedMetersPerSecond * 2 / RobotConstants.WHEEL_DIAMETER_METERS
            val blAngle = blOptimized.angle.radians

            val brOptimized = SwerveModuleState.optimize(moduleStates[3], (inputsBR.angleTurn))
            val brVelocity = brOptimized.speedMetersPerSecond * 2 / RobotConstants.WHEEL_DIAMETER_METERS
            // val brVelocity = moduleStates[3].speedMetersPerSecond
            val brAngle = brOptimized.angle.radians
            // val brAngle = moduleStates[3].angle.radians

            flDrive.setSetpoint(flVelocity)
            frDrive.setSetpoint(frVelocity)
            blDrive.setSetpoint(blVelocity)
            brDrive.setSetpoint(brVelocity)

            flTurn.setSetpoint(flAngle)
            frTurn.setSetpoint(frAngle)
            blTurn.setSetpoint(blAngle)
            brTurn.setSetpoint(brAngle)
            Logger.recordOutput("Swerve/Module States", arrayOf(moduleStates))
        }
}
