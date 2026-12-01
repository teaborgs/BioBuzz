
package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.qualcomm.robotcore.hardware.HardwareMap;

public final class PinpointDrive {

    public final MecanumDrive drive;
    public final PinpointLocalizer localizer;

    public PinpointDrive(HardwareMap hardwareMap, Pose2d pose) {
        localizer = new PinpointLocalizer(hardwareMap, 1.0 / 13.2629, pose);
        drive = new MecanumDrive(hardwareMap, pose, localizer);
    }

    public PoseVelocity2d updatePoseEstimate() {
        return drive.updatePoseEstimate();
    }

    public void setDrivePowers(PoseVelocity2d powers) {
        drive.setDrivePowers(powers);
    }

    public TrajectoryActionBuilder actionBuilder(Pose2d beginPose) {
        return drive.actionBuilder(beginPose);
    }
}
