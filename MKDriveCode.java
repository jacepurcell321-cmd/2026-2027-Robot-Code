package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

@TeleOp(name = "MKDriveCode", group = "Primary")
public class MKDriveCode extends LinearOpMode {
    private RobotHardware robot = new RobotHardware();


    @Override
    public void runOpMode() throws InterruptedException {
        // Initialize robot hardware
        robot.init(hardwareMap);

        // Wait for start
        while (!isStarted()) {
            telemetryUpdate();
        }
        waitForStart();
        while (opModeIsActive()) {
            driveControl();
            telemetryUpdate();
        }
    }

    private void driveControl() {
        // Adjust drive power based on triggers/bumpers
        if (gamepad1.right_bumper) {
            robot.setDrivePower(1.0);
        } else if (gamepad1.right_trigger >= 0.2) {
            robot.setDrivePower(0.63);
        } else if (gamepad1.left_trigger >= 0.2) {
            robot.setDrivePower(0.25);
        }

        // Handle mecanum drive
        double x = -gamepad1.left_stick_x;
        double y = gamepad1.left_stick_y;
        double turn = -gamepad1.right_stick_x;
        if (Math.abs(gamepad2.left_stick_x) > .2) {
            turn = -gamepad2.right_stick_x - .2;
        }
        robot.mecanumDrive(x, y, turn);
    }


    private void telemetryUpdate() {
        telemetry.update();
    }
}