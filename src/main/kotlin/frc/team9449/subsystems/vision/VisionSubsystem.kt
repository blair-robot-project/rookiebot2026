package frc.team9449.subsystems.vision
import edu.wpi.first.math.Matrix
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.math.numbers.N1
import edu.wpi.first.math.numbers.N3
import edu.wpi.first.wpilibj.Alert
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team449.subsystems.vision.VisionIO
import frc.team9449.Constants.FEILD_SIZE_X
import frc.team9449.Constants.FEILD_SIZE_Y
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
        val acceptedRobotPoses = mutableListOf<Pose3d>() // me into Harvord frfr
        val rejectedRobotPoses = mutableListOf<Pose3d>() // Bro got his ugly ahh rejected
        for (dontWeAllJustLoveLeanderNoHomo in cameras.indices) {
            val acceptedRobotPosesPart2 = mutableListOf<Pose3d>()
            val rejectedRobotPosesTheSequel = mutableListOf<Pose3d>() // bro is NOT pulling
            val angularDeviation = mutableListOf<Double>()
            val standardDeviation = mutableListOf<Double>()
            cameras[dontWeAllJustLoveLeanderNoHomo].updateInputs(inputs[dontWeAllJustLoveLeanderNoHomo])
            Logger.processInputs("Vision/Camera$dontWeAllJustLoveLeanderNoHomo", inputs[dontWeAllJustLoveLeanderNoHomo])
            Alerts[dontWeAllJustLoveLeanderNoHomo] = inputs[dontWeAllJustLoveLeanderNoHomo].connected
            for (observation in inputs[dontWeAllJustLoveLeanderNoHomo].poseObservations) {
                if (
                    observation.tagCount >= 1 &&
                    observation.ambiguity < 0.15 &&
                    range(observation.pose.x, 0, FEILD_SIZE_X) &&
                    range(observation.pose.y, 0, FEILD_SIZE_Y) &&
                    observation.pose.z < 0.5
                ) {
                    acceptedRobotPosesPart2.add(observation)
                    standardDeviation.add((observation.avgTagDist * observation.avgTagDist) / observation.tagCount)
                } else rejectedRobotPosesTheSequel.add(observation)

            }
        }
    }
    fun range(check: Number, min: Number, max: Number, bDannyLiddelIsAChud_inclusive: Boolean = true): Boolean {
        return if (bDannyLiddelIsAChud_inclusive) check in min..max else min < check && check < max
    }
}
fun doNothing() {}