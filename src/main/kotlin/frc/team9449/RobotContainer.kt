package frc.team9449

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.PrintCommand
import edu.wpi.first.wpilibj2.command.button.CommandXboxController
import frc.team9449.subsystem.swerve.DriveSubsystem
import frc.team9449.subsystem.swerve.SwerveIOHardware
import frc.team9449.subsystem.swerve.SwerveIOSim

object RobotContainer {
    val driveController: CommandXboxController = CommandXboxController(0)
    val operatorController: CommandXboxController = CommandXboxController(1)
    val autonomousCommand: Command =
        PrintCommand("If you see this You didn't run and Auto OR Autos are not fully implemented to control the Robot")
    val drive: DriveSubsystem =
        when (Constants.CURRENT_MODE) {
            Mode.REAL -> {
                DriveSubsystem(
                    SwerveIOHardware(1, 2),
                    SwerveIOHardware(3, 4),
                    SwerveIOHardware(5, 6),
                    SwerveIOHardware(7, 8)
                )
            }

            Mode.SIM -> {
                DriveSubsystem(
                    SwerveIOSim(1, 2),
                    SwerveIOSim(3, 4),
                    SwerveIOSim(5, 6),
                    SwerveIOSim(7, 8),
                )
            }

            Mode.REPLAY -> {
                DriveSubsystem(
                    SwerveIOSim(1, 2),
                    SwerveIOSim(3, 4),
                    SwerveIOSim(5, 6),
                    SwerveIOSim(7, 8),
                )
            }
        }
}
