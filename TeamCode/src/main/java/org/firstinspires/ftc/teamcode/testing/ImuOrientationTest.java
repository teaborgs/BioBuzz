
package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.PinpointDrive;

@TeleOp(name = "IMU Orientation Test", group = "Testing")
public class ImuOrientationTest extends OpMode {

	private PinpointDrive drive;

	@Override
	public void init() {
		drive = new PinpointDrive(hardwareMap, new com.acmerobotics.roadrunner.Pose2d(0, 0, 0));
		drive.localizer.driver.resetPosAndIMU();
	}

	@Override
	public void loop() {
		drive.localizer.driver.update();

		double heading = drive.localizer.driver.getHeading(
				org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit.RADIANS
		);

		telemetry.addData("Yaw (deg)", Math.toDegrees(heading));
		telemetry.addData("Device Status", drive.localizer.driver.getDeviceStatus());
		telemetry.update();
	}
}
