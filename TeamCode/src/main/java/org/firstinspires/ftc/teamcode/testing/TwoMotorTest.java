package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.BaseOpMode;
import org.firstinspires.ftc.teamcode.InputSystem;

@TeleOp(name = "Two Motor Test", group = "Testing")
public final class TwoMotorTest extends BaseOpMode
{
	private static final double MOTOR1_POWER = -0.61;
	private static final double MOTOR2_POWER = 1.0;

	private static final double TICKS_PER_REV = 28.0;
	private static final double MAX_RPM = 6000.0;
	private static final double RPM_TOLERANCE = 100.0;

	private static final double MAX_TICKS_PER_SEC = MAX_RPM * TICKS_PER_REV / 60.0;
	private static final double kP = 10.0;
	private static final double kI = 0.0;
	private static final double kD = 0.0;
	private static final double kF = 32767.0 / MAX_TICKS_PER_SEC;

	private static final double SERVO1_REST_POS = 0.0;
	private static final double SERVO1_SHOOT_POS = 1.0;

	private final InputSystem.Key motor1Key = new InputSystem.Key("right_bumper");
	private final InputSystem.Key motor2Key = new InputSystem.Key("a");

	private DcMotorEx motor1, motor2;
	private Servo servo1;

	private double targetTicksPerSec = 0;

	@Override
	protected void OnInitialize()
	{
		motor1 = hardwareMap.get(DcMotorEx.class, "motor1");
		motor2 = hardwareMap.get(DcMotorEx.class, "motor2");
		servo1 = hardwareMap.get(Servo.class, "servo1");

		motor1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
		motor1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
		motor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
		motor1.setDirection(DcMotorSimple.Direction.FORWARD);
		motor1.setVelocityPIDFCoefficients(kP, kI, kD, kF);

		motor2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
		motor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
		motor2.setDirection(DcMotorSimple.Direction.REVERSE);

		servo1.setPosition(SERVO1_REST_POS);
	}

	@Override
	protected void jOnInitialize()
	{

	}

	@Override
	protected void OnRun()
	{
		if(input1.isPressed(motor1Key))
		{
			targetTicksPerSec = MOTOR1_POWER * MAX_TICKS_PER_SEC;
			motor1.setVelocity(targetTicksPerSec);
			servo1.setPosition(SERVO1_SHOOT_POS);
		}
		else
		{
			targetTicksPerSec = 0;
			motor1.setPower(0);
			servo1.setPosition(SERVO1_REST_POS);
		}

		motor2.setPower(input1.isPressed(motor2Key) ? MOTOR2_POWER : 0);
	}

	private static double toRpm(double ticksPerSec)
	{
		return ticksPerSec * 60.0 / TICKS_PER_REV;
	}

	@Override
	protected void OnTelemetry(Telemetry telemetry)
	{
		double rpm = toRpm(motor1.getVelocity());
		double targetRpm = toRpm(targetTicksPerSec);

		telemetry.addData("[INFO] Motor 1 Target RPM", (int) targetRpm);
		telemetry.addData("[INFO] Motor 1 RPM", (int) rpm);
		telemetry.addData("[INFO] Motor 1 Eroare RPM", (int) (targetRpm - rpm));
		telemetry.addData("[INFO] Motor 1 La viteza", targetRpm != 0 && Math.abs(targetRpm - rpm) <= RPM_TOLERANCE);
		telemetry.addData("[INFO] Motor 1 Power", motor1.getPower());
		telemetry.addData("[INFO] Motor 1 Current", motor1.getCurrent(CurrentUnit.AMPS));

		telemetry.addData("[INFO] Servo 1 Pos", servo1.getPosition());

		telemetry.addData("[INFO] Motor 2 Power", motor2.getPower());
		telemetry.addData("[INFO] Motor 2 Current", motor2.getCurrent(CurrentUnit.AMPS));
	}
}