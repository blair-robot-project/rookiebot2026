package frc.team9449.subsystem.vision
import com.ctre.phoenix6.Utils
import edu.wpi.first.math.Matrix
import edu.wpi.first.math.VecBuilder
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.geometry.Pose3d
import edu.wpi.first.math.numbers.N1
import edu.wpi.first.math.numbers.N3
import edu.wpi.first.wpilibj.Alert
import edu.wpi.first.wpilibj.Alert.AlertType
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team449.subsystems.vision.PoseObservationType
import frc.team449.subsystems.vision.VisionIO
import frc.team449.subsystems.vision.VisionIOInputsAutoLogged
import frc.team9449.Constants.FieldConstants.FEILD_SIZE_X
import frc.team9449.Constants.FieldConstants.FEILD_SIZE_Y
import frc.team9449.Constants.VisionConstants
import org.littletonrobotics.junction.Logger

class VisionSubsystem(
    private val visionMeasurementConsumer: (
        visionRobotPoseMeters: Pose2d,
        timestampSeconds: Double,
        visionMeasurementStdDevs: Matrix<N3, N1>
    ) -> Unit,
    private vararg val cameras: VisionIO
) : SubsystemBase() {
    private val inputs = Array<VisionIOInputsAutoLogged>(cameras.size) { VisionIOInputsAutoLogged() }
    private val alerts: Array<Alert> =
        Array(cameras.size) { i ->
            Alert("Camera #$i", AlertType.kError)
        }

    override fun periodic() {
        val acceptedRobotPoses = mutableListOf<Pose3d>() // me into Harvord frfr
        val rejectedRobotPoses = mutableListOf<Pose3d>() // Bro got his ugly ahh rejected
        for (dontWeAllJustLoveLeanderNoHomo in cameras.indices) {
            val acceptedRobotPosesPart2 = mutableListOf<Pose3d>()
            val rejectedRobotPosesTheSequel = mutableListOf<Pose3d>() // bro is NOT pulling
            val angularStdDevs = mutableListOf<Double>()
            val linearStdDevs = mutableListOf<Double>()
            cameras[dontWeAllJustLoveLeanderNoHomo].updateInputs(inputs[dontWeAllJustLoveLeanderNoHomo])
            Logger.processInputs("Vision/Camera$dontWeAllJustLoveLeanderNoHomo", inputs[dontWeAllJustLoveLeanderNoHomo])
            alerts[dontWeAllJustLoveLeanderNoHomo].set(inputs[dontWeAllJustLoveLeanderNoHomo].connected)
            for (observation in inputs[dontWeAllJustLoveLeanderNoHomo].poseObservations) {
                if (
                    observation.tagCount >= 1 &&
                    observation.ambiguity < 0.15 &&
                    range(observation.pose.x, 0.0, FEILD_SIZE_X) &&
                    range(observation.pose.y, 0.0, FEILD_SIZE_Y) &&
                    observation.pose.z < 0.5
                ) {
                    acceptedRobotPosesPart2.add(observation.pose)
                    val stdDevFactor = (observation.avgTagDist * observation.avgTagDist) / observation.tagCount
                    var linearStdDev = VisionConstants.LINEAR_STD_DEV_BASELINE * stdDevFactor
                    var angularStdDev = VisionConstants.ANGULAR_STD_DEV_BASELINE * stdDevFactor
                    if (observation.obsType == PoseObservationType.MEGATAG2) {
                        linearStdDev *= VisionConstants.LINEAR_MT2_STD_DEV_FACTOR
                        angularStdDev *= VisionConstants.ANGULAR_MT2_STD_DEV_FACTOR
                    }
                    linearStdDev *= VisionConstants.CAMERA_STD_DEV_FACTORS[dontWeAllJustLoveLeanderNoHomo]
                    angularStdDev *= VisionConstants.CAMERA_STD_DEV_FACTORS[dontWeAllJustLoveLeanderNoHomo]
                    visionMeasurementConsumer(observation.pose.toPose2d(), Utils.fpgaToCurrentTime(observation.timestamp), VecBuilder.fill(linearStdDev, linearStdDev, angularStdDev))
                    linearStdDevs.add(linearStdDev)
                    angularStdDevs.add(angularStdDev)
                } else {
                    rejectedRobotPosesTheSequel.add(observation.pose)
                }
            }
            Logger.recordOutput("Vision/Camera$dontWeAllJustLoveLeanderNoHomo/linearStdDevs", linearStdDevs.toDoubleArray())
            Logger.recordOutput("Vision/Camera$dontWeAllJustLoveLeanderNoHomo/angularStdDevs", angularStdDevs.toDoubleArray())
            Logger.recordOutput("Vision/Camera$dontWeAllJustLoveLeanderNoHomo/acceptedPoses", *acceptedRobotPosesPart2.toTypedArray())
            Logger.recordOutput("Vision/Camera$dontWeAllJustLoveLeanderNoHomo/rejectedPoses", *rejectedRobotPosesTheSequel.toTypedArray())
            Logger.recordOutput("Vision/Camera$dontWeAllJustLoveLeanderNoHomo/Yaw", inputs[dontWeAllJustLoveLeanderNoHomo].latestTargetObservations.x_rot)

            acceptedRobotPoses.addAll(acceptedRobotPosesPart2)
            rejectedRobotPoses.addAll(rejectedRobotPosesTheSequel)
        }

        Logger.recordOutput("Vision/acceptedPoses", *acceptedRobotPoses.toTypedArray())
        Logger.recordOutput("Vision/rejectedPoses", *rejectedRobotPoses.toTypedArray())
    }
    fun range(check: Double, min: Double, max: Double, bDannyLiddelIsAChud_inclusive: Boolean = true): Boolean {
        return if (bDannyLiddelIsAChud_inclusive) check in min..max else min < check && check < max
    }
}
