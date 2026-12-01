package org.firstinspires.ftc.teamcode.testing;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "Pinpoint Rotation Test (Controlled)", group = "Tuning")
public class PinpointRotationTest extends LinearOpMode {

	@Override
	public void runOpMode() throws InterruptedException {
		Pose2d startPose = new Pose2d(0, 0, 0);
		PinpointDrive drive = new PinpointDrive(hardwareMap, startPose);

		drive.localizer.setPose(startPose);

		telemetry.addLine("Ready. Robot will spin slowly in place.");
		telemetry.update();

		waitForStart();
		if (isStopRequested()) return;

		double testDurationSec = 4.0;
		double rotationPower = 0.2;

		long startTime = System.nanoTime();

		while (opModeIsActive()) {
			double elapsedSec = (System.nanoTime() - startTime) / 1e9;
			if (elapsedSec > testDurationSec) break;

			drive.drive.leftFront.setPower(rotationPower);
			drive.drive.leftBack.setPower(rotationPower);
			drive.drive.rightFront.setPower(-rotationPower);
			drive.drive.rightBack.setPower(-rotationPower);

			PoseVelocity2d vel = drive.updatePoseEstimate();
			Pose2d p = drive.localizer.getPose();

			telemetry.addData("Time (s)", "%.1f", elapsedSec);
			telemetry.addData("ODO X (in)", "%.3f", p.position.x);
			telemetry.addData("ODO Y (in)", "%.3f", p.position.y);
			telemetry.addData("ODO H (deg)", "%.1f", Math.toDegrees(p.heading.toDouble()));
			telemetry.addData("Rot Power", rotationPower);
			telemetry.update();
		}

		drive.drive.leftFront.setPower(0);
		drive.drive.leftBack.setPower(0);
		drive.drive.rightFront.setPower(0);
		drive.drive.rightBack.setPower(0);

		drive.updatePoseEstimate();
		Pose2d endPose = drive.localizer.getPose();

		telemetry.addLine("=== Rotation Test Done ===");
		telemetry.addData("Final ODO X (in)", "%.3f", endPose.position.x);
		telemetry.addData("Final ODO Y (in)", "%.3f", endPose.position.y);
		telemetry.addData("Final ODO H (deg)", "%.1f", Math.toDegrees(endPose.heading.toDouble()));
		telemetry.update();

		sleep(5000);
	}
}
