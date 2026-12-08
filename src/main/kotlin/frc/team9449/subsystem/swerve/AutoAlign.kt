package frc.team9449.subsystem.swerve

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.kinematics.ChassisSpeeds
import edu.wpi.first.wpilibj2.command.Command
import frc.team9449.Constants.SwerveDriveConstants

class AutoAlign(
    private val drive: SwerveSubsystem,
    private val targetPose: Pose2d
) : Command() {
    init {
        addRequirements(drive)
    }
    private val xPID: PIDController = PIDController(
        SwerveDriveConstants.X_PID_KP,
        SwerveDriveConstants.X_PID_KI,
        SwerveDriveConstants.X_PID_KD
    )
    private val yPID: PIDController = PIDController(
        SwerveDriveConstants.Y_PID_KP,
        SwerveDriveConstants.Y_PID_KI,
        SwerveDriveConstants.Y_PID_KD
    )
    private val headingPID: PIDController = PIDController(
        SwerveDriveConstants.HEADING_PID_KP,
        SwerveDriveConstants.HEADING_PID_KI,
        SwerveDriveConstants.HEADING_PID_KD
    )
    override fun initialize() {
        headingPID.enableContinuousInput(-Math.PI, Math.PI)

        xPID.setTolerance(SwerveDriveConstants.X_PID_TOL)
        yPID.setTolerance(SwerveDriveConstants.Y_PID_TOL)
        headingPID.setTolerance(SwerveDriveConstants.HEADING_PID_TOL)

        xPID.setpoint = targetPose.x
        yPID.setpoint = targetPose.y
        headingPID.setpoint = targetPose.rotation.radians
    }

    override fun execute() {
        drive.setSpeeds(
            { calculate(drive.estimatedPose(), targetPose).vxMetersPerSecond },
            { calculate(drive.estimatedPose(), targetPose).vyMetersPerSecond },
            { calculate(drive.estimatedPose(), targetPose).omegaRadiansPerSecond }
        )
    }
    fun calculate(currentPose: Pose2d, endPose: Pose2d): ChassisSpeeds {
        xPID.setpoint = endPose.x
        yPID.setpoint = endPose.y
        headingPID.setpoint = endPose.rotation.radians
        val xSpeed = xPID.calculate(currentPose.x)
        val ySpeed = yPID.calculate(currentPose.y)
        val rotSpeed = headingPID.calculate(currentPose.rotation.radians)
        return ChassisSpeeds.fromFieldRelativeSpeeds(
            xSpeed,
            ySpeed,
            rotSpeed,
            Rotation2d(currentPose.rotation.radians)
        )
    }
}
