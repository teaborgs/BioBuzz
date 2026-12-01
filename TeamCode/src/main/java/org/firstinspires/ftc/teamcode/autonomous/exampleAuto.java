
package org.firstinspires.ftc.teamcode.autonomous;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.acmerobotics.roadrunner.SequentialAction;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.BaseOpMode;
import org.firstinspires.ftc.teamcode.RobotHardware;
import org.firstinspires.ftc.teamcode.autonomous.waypoints.exampleWaypoints;
import org.firstinspires.ftc.teamcode.systems.IntakeSystem;

@Autonomous(name = "Example Auto", group = "Examples")
public class exampleAuto extends BaseOpMode {

    private RobotHardware robot;

    // Initialize robot hardware
    @Override
    protected void OnInitialize() {
        robot = new RobotHardware(hardwareMap);
        robot.init();
    }

    @Override
    protected void jOnInitialize() {
    }

    // Main autonomous routine
    @Override
    protected void OnRun() {
        robot.drivetrain.updatePoseEstimate();

        // Build movement actions
        Action moveToShoot = robot.drivetrain.actionBuilder(exampleWaypoints.START)
                .setTangent(Math.toRadians(90))
                .lineToY(exampleWaypoints.SHOOT.position.y)
                .build();

        Action moveToPickup = robot.drivetrain.actionBuilder(exampleWaypoints.SHOOT)
                .strafeTo(exampleWaypoints.PICKUP.position)
                .build();

        // Define mechanism actions
        Action startIntake = packet -> {
            robot.intake.setIntakeDirection(IntakeSystem.IntakeDirection.FORWARD);
            return false;
        };

        Action stopIntake = packet -> {
            robot.intake.setIntakeDirection(IntakeSystem.IntakeDirection.STOP);
            return false;
        };

        // Execute actions in sequence
        Actions.runBlocking(
                new SequentialAction(
                        moveToShoot,
                        startIntake,
                        moveToPickup,
                        stopIntake
                )
        );
    }
}
