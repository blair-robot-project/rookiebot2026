package frc.team9449

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.PrintCommand
import edu.wpi.first.wpilibj2.command.button.CommandXboxController
import frc.team449.subsystems.vision.VisionIOLimelight
import frc.team9449.Constants.Mode
import frc.team9449.subsystem.arm.ArmIOHardware
import frc.team9449.subsystem.arm.ArmIOSim
import frc.team9449.subsystem.arm.ArmSubsystem
import frc.team9449.subsystem.arm.Manip.ManipIOHardware
import frc.team9449.subsystem.arm.Manip.ManipIOSim
import frc.team9449.subsystem.auto.BLineRoutines
import frc.team9449.subsystem.manip.ManipSubsystem
import frc.team9449.subsystem.swerve.SwerveIOHardware
import frc.team9449.subsystem.swerve.SwerveIOSim
import frc.team9449.subsystem.swerve.SwerveSubsystem
import frc.team9449.subsystem.vision.VisionIOPhotonSim
import frc.team9449.subsystem.vision.VisionSubsystem
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser

object RobotContainer {
    val driveController: CommandXboxController = CommandXboxController(0)
    val operatorController: CommandXboxController = CommandXboxController(1)
    var autonomousCommand: Command =
        PrintCommand("If you see this You didn't run and Auto OR Autos are not fully implemented to control the Robot")
    val drive: SwerveSubsystem =
        when (Constants.CURRENT_MODE) {
            Mode.REAL -> {
                SwerveSubsystem(
                    SwerveIOHardware(1, 2, 0),
                    SwerveIOHardware(3, 4, 1),
                    SwerveIOHardware(5, 6, 2),
                    SwerveIOHardware(7, 8, 3)
                )
            }

            Mode.SIM -> {
                SwerveSubsystem(
                    SwerveIOSim(1, 2),
                    SwerveIOSim(3, 4),
                    SwerveIOSim(5, 6),
                    SwerveIOSim(7, 8),
                )
            }

            Mode.REPLAY -> {
                SwerveSubsystem(
                    SwerveIOSim(1, 2),
                    SwerveIOSim(3, 4),
                    SwerveIOSim(5, 6),
                    SwerveIOSim(7, 8),
                )
            }
        }
    val manip: ManipSubsystem = ManipSubsystem(
        when (Constants.CURRENT_MODE) {
            Mode.REAL -> ManipIOHardware()
            Mode.SIM -> ManipIOSim()
            Mode.REPLAY -> ManipIOSim()
        },
    )

    val arm: ArmSubsystem = ArmSubsystem(
        when (Constants.CURRENT_MODE) {
            Constants.Mode.REAL -> {
                ArmIOHardware()
            }
            Constants.Mode.SIM -> {
                ArmIOSim()
            }
            Constants.Mode.REPLAY -> {
                ArmIOSim()
            }
        }
    )

    val vision: VisionSubsystem =
        if (Constants.CURRENT_MODE == Constants.Mode.REAL) {
            VisionSubsystem(
                drive::poseEstimatorAddVision,
                VisionIOLimelight(
                    Constants.VisionConstants.CAMERA_ONE_NAME,
                    { drive.estimatedPose() },
                    { drive.getAngularVelocity() },
                    Constants.VisionConstants.ROBOT_TO_CAMERA_ONE
                ),
                VisionIOLimelight(
                    Constants.VisionConstants.CAMERA_TWO_NAME,
                    { drive.estimatedPose() },
                    { drive.getAngularVelocity() },
                    Constants.VisionConstants.ROBOT_TO_CAMERA_TWO
                )
            )
        } else {
            VisionSubsystem(
                drive::poseEstimatorAddVision,
                VisionIOPhotonSim(
                    Constants.VisionConstants.CAMERA_ONE_NAME,
                    Constants.VisionConstants.ROBOT_TO_CAMERA_ONE,
                    { drive.estimatedPose() }
                ),
                VisionIOPhotonSim(
                    Constants.VisionConstants.CAMERA_ONE_NAME,
                    Constants.VisionConstants.ROBOT_TO_CAMERA_TWO,
                    { drive.estimatedPose() }
                )
            )
        }

    val autoRoutines =
        BLineRoutines(drive, manip, arm) // or a list of all the other subsystems?
    val autoChooser = LoggedDashboardChooser<Command>("Auto Routines")
}
