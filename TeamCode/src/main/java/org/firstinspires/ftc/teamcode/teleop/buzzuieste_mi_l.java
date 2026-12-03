package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.BaseOpMode;
import org.firstinspires.ftc.teamcode.InputSystem;
import org.firstinspires.ftc.teamcode.systems.IntakeSystem;
import org.firstinspires.ftc.teamcode.systems.OuttakeSystem;

@TeleOp(name = "buzzuieste_mi_l", group = "Testing")
public final class buzzuieste_mi_l extends BaseOpMode
{
    private static final double MAX_RPM = 6000.0;
    private static final double SHOOT_POWER = 0.61;
    private static final double RPM_TOLERANCE = 100.0;


    private static final double STOPPER_BLOCK_POS = 0.02;
    private static final double STOPPER_OPEN_POS  = 0.98;

    private final InputSystem.Key shooterKey = new InputSystem.Key("a");
    private final InputSystem.Key intakeKey = new InputSystem.Key("right_bumper");
    private final InputSystem.Key intakeReverseKey = new InputSystem.Key("b");

    private OuttakeSystem outtake1;
    private IntakeSystem intake;
    private Servo intakeStopper;

    private double targetRpm = 0;

    @Override
    protected void OnInitialize()
    {
        OuttakeSystem.kV = 1.0 / MAX_RPM;

        outtake1 = new OuttakeSystem(
                hardwareMap.get(DcMotorEx.class, "outtake1"),
                DcMotorSimple.Direction.FORWARD
        );
        if (hardwareMap.voltageSensor.iterator().hasNext())
        {
            VoltageSensor vs = hardwareMap.voltageSensor.iterator().next();
            outtake1.setVoltageSensor(vs);
        }
        outtake1.init();

        intake = new IntakeSystem(hardwareMap.get(DcMotorEx.class, "intake"));
        intake.init();

        intakeStopper = hardwareMap.get(Servo.class, "intakeStopper");
        intakeStopper.setPosition(STOPPER_BLOCK_POS);
    }

    @Override
    protected void jOnInitialize()
    {

    }

    @Override
    protected void OnRun()
    {
        // ---- Shooter + stopper pe A ----
        if (input1.isPressed(shooterKey))
        {
            targetRpm = SHOOT_POWER * MAX_RPM;
            outtake1.setRpm(targetRpm);
            intakeStopper.setPosition(STOPPER_OPEN_POS);
        }
        else
        {
            targetRpm = 0;
            outtake1.stop();
            intakeStopper.setPosition(STOPPER_BLOCK_POS);
        }

        // ---- Intake: R1 = înainte, B = invers ----
        if (input1.isPressed(intakeReverseKey))
        {
            intake.setIntakeDirection(IntakeSystem.IntakeDirection.REVERSE);
        }
        else if (input1.isPressed(intakeKey))
        {
            intake.setIntakeDirection(IntakeSystem.IntakeDirection.FORWARD);
        }
        else
        {
            intake.setIntakeDirection(IntakeSystem.IntakeDirection.STOP);
        }
    }

    @Override
    protected void OnTelemetry(Telemetry telemetry)
    {
        double rpm = outtake1.getRpm();

        telemetry.addData("[INFO] Shooter Target RPM", (int) targetRpm);
        telemetry.addData("[INFO] Shooter RPM", (int) rpm);
        telemetry.addData("[INFO] Shooter Eroare RPM", (int) (targetRpm - rpm));
        telemetry.addData("[INFO] Shooter La viteza", targetRpm != 0 && Math.abs(targetRpm - rpm) <= RPM_TOLERANCE);
        telemetry.addData("[INFO] Shooter Power", outtake1.raw().getPower());
        telemetry.addData("[INFO] Shooter Current", outtake1.raw().getCurrent(CurrentUnit.AMPS));

        telemetry.addData("[INFO] Stopper Pos", intakeStopper.getPosition());

        telemetry.addData("[INFO] Intake Power", intake.getMotor().getPower());
        telemetry.addData("[INFO] Intake Current", intake.getMotor().getCurrent(CurrentUnit.AMPS));
    }
}