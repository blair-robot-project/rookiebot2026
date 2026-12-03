package frc.team9449

import edu.wpi.first.wpilibj2.command.Command
import frc.team9449.auto.BLineRoutines
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser

object RobotContainer {
    private val drive = DriveSubsystem(DriveIOHardware())
    private val manip = ManipSubsystem(ManipIOHardware())
    private val arm = ArmSubsystem(ArmIOHardware())

    val routines = BLineRoutines(drive, manip, arm)
    val autoChooser = LoggedDashboardChooser<Command>("Auto Choices")
}