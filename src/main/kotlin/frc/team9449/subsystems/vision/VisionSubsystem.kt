package frc.team9449.subsystems.vision

import edu.wpi.first.math.Matrix
import edu.wpi.first.math.geometry.Pose2d
import edu.wpi.first.math.numbers.N1
import edu.wpi.first.math.numbers.N3
import edu.wpi.first.wpilibj.Alert
import edu.wpi.first.wpilibj2.command.Subsystem
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team449.subsystems.vision.VisionIO

class VisionSubsystem(
    private val visionMeasurementConsumer: (
        visionRobotPoseMeters: Pose2d,
        timestampSeconds: Double,
        visionMeasurementStdDevs: Matrix<N3, N1>
    ) -> Unit,
    private vararg val cameras: VisionIO
) : SubsystemBase() {
    private val inputs: Array<VisionIOInputsAutoLogged> = Array(cameras.size) { VisionIOInputsAutoLogged() }
    val LeanderIsSoCool_Alerts = arrayOfNulls<Alert>(cameras.size)
    override fun periodic() {
    }
}
