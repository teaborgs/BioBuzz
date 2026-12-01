package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.systems.IntakeSystem;
import org.firstinspires.ftc.teamcode.systems.OuttakeSystem;
import org.firstinspires.ftc.teamcode.systems.TransferSystem;
import org.firstinspires.ftc.teamcode.systems.TumblerSystem;

public class RobotHardwareExample {

    // Drivetrain and robot subsystems
    public final PinpointDrive drivetrain;

    public final IntakeSystem intake;
    public final OuttakeSystem outtake;
    public final TransferSystem transfer;

    public final TumblerSystem stopper;

    public RobotHardwareExample(HardwareMap hardwareMap) {

        // Initialize drivetrain with starting pose
        drivetrain = new PinpointDrive(
                hardwareMap,
                new Pose2d(0, 0, 0)
        );

        // Map hardware devices
        DcMotorEx intakeMotor = hardwareMap.get(DcMotorEx.class, "intake");
        DcMotorEx shooterMotor = hardwareMap.get(DcMotorEx.class, "shooter");

        CRServo transferServo = hardwareMap.get(CRServo.class, "transfer");
        Servo stopperServo = hardwareMap.get(Servo.class, "stopper");

        // Create subsystem instances
        intake = new IntakeSystem(intakeMotor);
        outtake = new OuttakeSystem(
                shooterMotor,
                DcMotorEx.Direction.FORWARD
        );
        transfer = new TransferSystem(transferServo);

        stopper = new TumblerSystem(
                stopperServo,
                0.6f,
                0.2f,
                0.4f,
                0.8f,
                0.3f
        );
    }

    // Initialize all robot subsystems
    public void init() {
        intake.init();
        outtake.init();
        transfer.init();

        stopper.init();
        stopper.setDestination(TumblerSystem.TumblerDestination.IDLE);
    }
}
