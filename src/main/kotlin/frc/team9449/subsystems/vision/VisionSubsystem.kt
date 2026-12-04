package frc.team9449.subsystems.vision
import edu.wpi.first.math.Matrix
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.math.numbers.N1
import edu.wpi.first.math.numbers.N3
import edu.wpi.first.wpilibj.Alert
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team449.subsystems.vision.VisionIO
import org.littletonrobotics.junction.Logger

class VisionSubsystem(
    private val visionMeasurementConsumer: (
        visionRobotPoseMeters: Pose2d,
        timestampSeconds: Double,
        visionMeasurementStdDevs: Matrix<N3, N1>
    ) -> Unit,
    private vararg val cameras: VisionIO
) : SubsystemBase() {
    private val inputs: Array<VisionIOInputsAutoLogged> = Array(cameras.size) { VisionIOInputsAutoLogged() }
    val Alerts: Array<Alert?> = arrayOfNulls(cameras.size)
    override fun periodic() {
        // Not really sure if these are supposed to be filled with any data but if they are it didn't say so therefore it's not my fault
        val acceptedRobotPoses = mutableSetOf<Pose3d>() // me into Harvord frfr
        val rejectedRobotPoses = mutableSetOf<Pose3d>() // Bro got his ugly ahh rejected
        for (dontWeAllJustLoveLeanderNoHomo in cameras.indices) {
            val acceptedRobotPosesPart2 = mutableSetOf<Pose3d>()
            val rejectedRobotPosesTheSequel = mutableSetOf<Pose3d>() // bro is NOT pulling
            cameras[dontWeAllJustLoveLeanderNoHomo].updateInputs(inputs[dontWeAllJustLoveLeanderNoHomo])
            Logger.processInputs("Vision/Camera$dontWeAllJustLoveLeanderNoHomo", inputs[dontWeAllJustLoveLeanderNoHomo])
            Alerts[dontWeAllJustLoveLeanderNoHomo] = inputs[dontWeAllJustLoveLeanderNoHomo].connected
        }
    }
}