package frc.team9449
import org.littletonrobotics.junction.LoggedRobot
import edu.wpi.first.math.MathUtil
import org.littletonrobotics.junction.LoggedRobot

class Robot : LoggedRobot() {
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
    override fun robotPeriodic() {}
    override fun autonomousInit() {}
    private val robotContainer = RobotContainer
    override fun robotInit() {
        robotContainer.drive.defaultCommand = robotContainer.drive.setSpeeds(
            { MathUtil.applyDeadband(-robotContainer.driveController.leftY, 0.2) },
            { MathUtil.applyDeadband(robotContainer.driveController.leftX, 0.2) },
            { MathUtil.applyDeadband(robotContainer.driveController.rightX, 0.2) }
        )
    }
}
