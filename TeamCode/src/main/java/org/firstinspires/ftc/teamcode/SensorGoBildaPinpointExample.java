package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;

import java.util.Locale;

@TeleOp(name = "goBILDA Pinpoint Odometry Example", group = "Linear OpMode")
public class SensorGoBildaPinpointExample extends LinearOpMode {

    GoBildaPinpointDriver odo;

    double oldTime = 0;

    @Override
    public void runOpMode() {

        odo = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        odo.setOffsets(-84.0, -168.0, DistanceUnit.MM);
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        odo.setEncoderDirections(
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD
        );

        odo.resetPosAndIMU();

        telemetry.addData("Status", "Initialized");
        telemetry.addData("X offset", odo.getXOffset(DistanceUnit.INCH));
        telemetry.addData("Y offset", odo.getYOffset(DistanceUnit.INCH));
        telemetry.addData("Device Version Number", odo.getDeviceVersion());
        telemetry.addData("Device Scalar", odo.getYawScalar());
        telemetry.update();

        waitForStart();
        resetRuntime();

        while (opModeIsActive()) {

            odo.update();

            if (gamepad1.a) {
                odo.resetPosAndIMU();
            }

            if (gamepad1.b) {
                odo.recalibrateIMU();
            }

            double newTime = getRuntime();
            double loopTime = newTime - oldTime;
            double frequency = loopTime > 0 ? 1.0 / loopTime : 0;
            oldTime = newTime;

            double x = odo.getPosX(DistanceUnit.INCH);
            double y = odo.getPosY(DistanceUnit.INCH);
            double h = odo.getHeading(AngleUnit.RADIANS);

            String data = String.format(
                    Locale.US,
                    "{X: %.3f, Y: %.3f, H: %.3f}",
                    x, y, h
            );

            telemetry.addData("Position", data);

            double xVel = odo.getVelX(DistanceUnit.INCH);
            double yVel = odo.getVelY(DistanceUnit.INCH);
            double hVel = odo.getHeadingVelocity(UnnormalizedAngleUnit.RADIANS);

            String velocity = String.format(
                    Locale.US,
                    "{XVel: %.3f, YVel: %.3f, HVel: %.3f}",
                    xVel, yVel, hVel
            );

            telemetry.addData("Velocity", velocity);
            telemetry.addData("X Encoder", odo.getEncoderX());
            telemetry.addData("Y Encoder", odo.getEncoderY());
            telemetry.addData("Pinpoint Frequency", odo.getFrequency());
            telemetry.addData("Status", odo.getDeviceStatus());
            telemetry.addData("REV Hub Frequency", frequency);

            telemetry.update();
        }
    }
}