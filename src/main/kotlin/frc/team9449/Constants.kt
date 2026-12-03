package frc.team9449

import edu.wpi.first.wpilibj.RobotBase

object Constants {
    val CURRENT_MODE = if (RobotBase.isReal()) Mode.REAL else Mode.SIM

    object AutoConstants
    object VisionConstants
    object FieldConstants
}
enum class Mode {
    REAL,
    SIM,
    REPLAY
}
object SwerveDriveConstants {

    const val TURN_KP = 0.5
    const val TURN_KI = 0.0
    const val TURN_KD = 0.06
    const val DRIVE_KP = 0.025
    const val DRIVE_KI = 0.0
    const val DRIVE_KD = 0.0006
    const val DRIVE_PID_TOLERANCE = 0.1
    const val TURN_PID_TOLERANCE = 0.1
}
object RobotConstants {
    const val ROBOT_WIDTH = 2.0
    const val ROBOT_LENGTH = 2.0
    const val WHEEL_DIAMETER_METERS = 2.0
    const val MAX_LINEAR_SPEED = 2.0
}
    object FieldConstants {
        // --- FIELD DIMENSIONS ---
        const val FIELD_LENGTH_METERS = 648 * 0.0254
        const val FIELD_WIDTH_METERS = 324 * 0.0254

        // --- FIELD ELEMENT DIMENSIONS ---
        const val TABLE_LENGTH_METERS = 47 * 0.0254
        const val RAMP_LENGTH_METERS = 90.750 * 0.0254
        const val RAMP_HEIGHT_METERS = 24 * 0.0254
        const val RAMP_WALL_DIST_METERS = 81.531 * 0.0254
        const val PANTRY_LENGTH_METERS = 97 * 0.0254
        const val PANTRY_HEIGHT_METERS = 7 * 0.0254
        const val PANTRY_WALL_DIST_METERS = 12 * 0.0254
        const val DEPOT_LENGTH_METERS = 5 * 0.0254
        const val DEPOT_HEIGHT_METERS = 27 * 0.0254
        const val DEPOT_WALL_DIST_VERT_METERS = 27.766 * 0.0254
        const val DEPOT_WALL_DIST_HORIZ_METERS = 142.611 * 0.0254
    }
