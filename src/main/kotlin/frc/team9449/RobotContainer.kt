package frc.team9449

import edu.wpi.first.math.geometry.Pose2d
import frc.team449.subsystems.vision.VisionIOLimelight
import frc.team9449.subsystems.vision.VisionIOPhotonSim
import frc.team9449.subsystems.vision.VisionSubsystem
import limelight.networktables.AngularVelocity3d
import java.util.function.Supplier

object RobotContainer{
    val vision: VisionSubsystem =
        if(Constants.CURRENT_MODE == Constants.Mode.REAL){
            VisionSubsystem( drive::addVisionMeasurement,
                VisionIOLimelight(VisionConstants.CAMERA_ONE_NAME,
                    { drive.pose },
                    { drive.angularVelocity },
                    VisionConstants.ROBOT_TO_CAMERA_ONE
                ),
                VisionIOLimelight(
                    VisionConstants.CAMERA_TWO_NAME,
                    { drive.pose },
                    { drive.angularVelocity },
                    VisionConstants.ROBOT_TO_CAMERA_TWO
                    )
            )
        }
        else{
            VisionSubsystem( drive::addVisionMeasurement,
                VisionIOPhotonSim(
                    VisionConstants.CAMERA_ONE_NAME,
                    VisionConstants.ROBOT_TO_CAMERA_ONE,
                    { drive.pose }
                ),
                VisionIOPhotonSim(
                    VisionConstants.CAMERA_ONE_NAME,
                    VisionConstants.ROBOT_TO_CAMERA_TWO,
                    { drive.pose }
                )
            )
        }
}
