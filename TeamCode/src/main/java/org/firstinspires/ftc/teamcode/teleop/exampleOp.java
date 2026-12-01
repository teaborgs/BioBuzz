package org.firstinspires.ftc.teamcode.teleop;

import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.BaseOpMode;
import org.firstinspires.ftc.teamcode.InputSystem;
import org.firstinspires.ftc.teamcode.RobotHardware;
import org.firstinspires.ftc.teamcode.systems.IntakeSystem.IntakeDirection;

@TeleOp(name = "Example TeleOp", group = "Examples")
public class exampleOp extends BaseOpMode {

    private RobotHardware robot;
    private InputSystem driveInput;

    // Centralized gamepad bindings
    private static class Keybindings {
        public static final InputSystem.Axis DRIVE_X = new InputSystem.Axis("left_stick_x");
        public static final InputSystem.Axis DRIVE_Y = new InputSystem.Axis("left_stick_y");

        public static final InputSystem.Key INTAKE = new InputSystem.Key("right_bumper");
        public static final InputSystem.Key INTAKE_REVERSE = new InputSystem.Key("b");
        public static final InputSystem.Key SHOOTER = new InputSystem.Key("a");
    }

    // Assign gamepad inputs
    @Override
    protected void OnInitialize() {
        driveInput = input1;
    }

    // Initialize robot hardware
    @Override
    protected void OnStart() {
        robot = new RobotHardware(hardwareMap);
        robot.init();
    }

    @Override
    protected void jOnInitialize() {

    }

    // Main TeleOp loop
    @Override
    protected void OnRun() {
        drive();
        intake();
        shooter();
    }

    // Mecanum drivetrain control
    private void drive() {
        double x = driveInput.getValue(Keybindings.DRIVE_X);
        double y = driveInput.getValue(Keybindings.DRIVE_Y);

        robot.drivetrain.setDrivePowers(
                new PoseVelocity2d(
                        new Vector2d(-y, -x),
                        0
                )
        );
    }

    // Control intake direction
    private void intake() {
        if (driveInput.isPressed(Keybindings.INTAKE)) {
            robot.intake.setIntakeDirection(IntakeDirection.FORWARD);
        } else if (driveInput.isPressed(Keybindings.INTAKE_REVERSE)) {
            robot.intake.setIntakeDirection(IntakeDirection.REVERSE);
        } else {
            robot.intake.setIntakeDirection(IntakeDirection.STOP);
        }
    }

    // Toggle shooter operation while holding the button
    private void shooter() {
        if (driveInput.isPressed(Keybindings.SHOOTER)) {
            robot.outtake1.setRpm(3500);
            robot.outtake2.setRpm(3500);
        } else {
            robot.outtake1.stop();
            robot.outtake2.stop();
        }
    }
}
