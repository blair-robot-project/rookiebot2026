package frc.team449

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.PrintCommand
import edu.wpi.first.wpilibj2.command.button.CommandXboxController
import frc.team449.subsystems.swerve.DriveSubsystem
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser

object RobotContainer {
    // driver controller
    val driveController: CommandXboxController = CommandXboxController(0)
    val operatorController: CommandXboxController = CommandXboxController(1)
    var autonomousCommand: Command = PrintCommand("If you see this, you probably didn't run an auto.")

    val bindings = Bindings(this)

    val autoChooser = LoggedDashboardChooser<Command>("Auto Routines")

    val drive: DriveSubsystem =
        when (Constants.CURRENT_MODE) {
            Constants.Mode.REAL -> {
                DriveSubsystem(
                    // module 1
                    // module 2
                    // module 3
                    // module 4
                )
            }
            Constants.Mode.SIM -> {
                DriveSubsystem(
                    // use ModuleIOSim for the ModuleIO's (since it's a sim robot)
                )
            }
            Constants.Mode.REPLAY -> { // we haven't talked about this yet, so don't worry for now
                DriveSubsystem(
                    // just pass in the same as you did for sim as a placeholder
                )
            }
        }
}
