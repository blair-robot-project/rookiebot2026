package frc.team9449
import edu.wpi.first.hal.FRCNetComm
import edu.wpi.first.hal.HAL
import edu.wpi.first.math.MathUtil
import edu.wpi.first.wpilibj.RobotController
import edu.wpi.first.wpilibj2.command.CommandScheduler
import org.littletonrobotics.junction.LoggedRobot
import org.littletonrobotics.junction.Logger
import org.littletonrobotics.junction.networktables.LoggedNetworkString
import org.littletonrobotics.junction.networktables.NT4Publisher
import kotlin.text.get

class Robot : LoggedRobot() {
    private val batteryInfo = LoggedNetworkString("Battery Name", "ENTER BATTERY NAME")

    init {
        HAL.report(FRCNetComm.tResourceType.kResourceType_Language, FRCNetComm.tInstances.kLanguage_Kotlin)
        Logger.addDataReceiver(NT4Publisher())
        Logger.start()
    }
    private val robotContainer = RobotContainer

    // I was told just override "all of the functions and leave them blank" but I don't know what the functions are so I only put the one that I know in. I also don't know what to put in the teleopPeriodic function.
    override fun teleopPeriodic() {
        // Danny Liddel said this was enough so if anything blows up you can blame him.
    }
    override fun teleopInit() {
        robotContainer.drive.gyro()
        // Same again, blame Danny
    }
    override fun autonomousPeriodic() {
        // Ditto
    }

    // I was also told to do the rest of the functions so here we are??? I'm lost :|
    override fun robotPeriodic() {
        CommandScheduler.getInstance().run()
        logBattery()
    }
    override fun robotInit() {
        robotContainer.autoRoutines.autoChooser(robotContainer.autoChooser)
        ControllerBindings().bindings()
        robotContainer.drive.defaultCommand =
            robotContainer.drive.setSpeeds(
                { MathUtil.applyDeadband(-robotContainer.driveController.leftY, 0.2) },
                { MathUtil.applyDeadband(-robotContainer.driveController.leftX, 0.2) },
                { MathUtil.applyDeadband(robotContainer.driveController.rightX, 0.2) }
            )
    }
    override fun autonomousInit() {
        robotContainer.autonomousCommand = robotContainer.autoChooser.get()
        CommandScheduler.getInstance().schedule(robotContainer.autonomousCommand)
    }

    fun logBattery() {
        Logger.recordOutput("Battery/Battery Voltage", RobotController.getBatteryVoltage())
        Logger.recordOutput("Battery/Name", batteryInfo.get())
    }
}
