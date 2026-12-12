package frc.team9449
import edu.wpi.first.hal.FRCNetComm
import edu.wpi.first.hal.HAL
import edu.wpi.first.wpilibj2.command.CommandScheduler
import org.littletonrobotics.junction.LoggedRobot
import org.littletonrobotics.junction.Logger
import org.littletonrobotics.junction.networktables.NT4Publisher

class Robot : LoggedRobot() {
    init {
        HAL.report(FRCNetComm.tResourceType.kResourceType_Language, FRCNetComm.tInstances.kLanguage_Kotlin)
        Logger.addDataReceiver(NT4Publisher())
        Logger.start()
    }
    // I was told just override "all of the functions and leave them blank" but I don't know what the functions are so I only put the one that I know in. I also don't know what to put in the teleopPeriodic function.
    override fun teleopPeriodic() {
        // Danny Liddel said this was enough so if anything blows up you can blame him.

    }
    override fun teleopInit() {
        // Same again, blame Danny
    }
    override fun autonomousPeriodic() {
        // Ditto
    }

    // I was also told to do the rest of the functions so here we are??? I'm lost :|
    override fun robotInit() {
        RobotContainer.operatorController.y().onTrue(RobotContainer.arm.setPosition(0.25))
    }
    override fun robotPeriodic() {
        CommandScheduler.getInstance().run()
    }
    override fun autonomousInit() {}
}
