
package org.firstinspires.ftc.teamcode.tuning;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.PinpointDrive;

@Autonomous(name = "SplineTestTuner", group = "tuning")
public final class SplineTestTuner extends LinearOpMode {
	@Override
	public void runOpMode() throws InterruptedException {
		Pose2d beginPose = new Pose2d(0, 0, 0);

		MecanumDrive.PARAMS.maxWheelVel = 30.0;
		MecanumDrive.PARAMS.maxProfileAccel = 25.0;

		MecanumDrive.PARAMS.maxAngVel = Math.PI / 3.0;
		MecanumDrive.PARAMS.maxAngAccel = Math.PI / 3.0;

		MecanumDrive.PARAMS.axialGain = 2.0;
		MecanumDrive.PARAMS.lateralGain = 1.2;
		MecanumDrive.PARAMS.headingGain = 2.0;

		MecanumDrive.PARAMS.axialVelGain = 0.0;
		MecanumDrive.PARAMS.lateralVelGain = 0.0;
		MecanumDrive.PARAMS.headingVelGain = 0.1;

		PinpointDrive drive = new PinpointDrive(hardwareMap, beginPose);

		waitForStart();
		if (isStopRequested()) return;

		Actions.runBlocking(
				drive.actionBuilder(beginPose)
						.splineTo(new Vector2d(24, 0), 0.0)
						.splineTo(new Vector2d(24, 24), Math.PI / 2.0)
						.splineTo(new Vector2d(18, 30), Math.PI / 2.0)
						.build()
		);
	}
}
