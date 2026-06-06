package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

@Autonomous(name = "Red Auto")
public class RedAuto extends LinearOpMode {

    private RobotHardware robot = new RobotHardware();

    @Override
    public void runOpMode() {

        robot.init(hardwareMap);

        waitForStart();

        if (opModeIsActive()) {

            // Forward
            robot.encoderDrive(1000, 0.5);

            while(opModeIsActive() && robot.areDriveMotorsBusy()) {
                idle();
            }

            // Red side strafe RIGHT
            robot.encoderStrafe(500, 0.5);

            while(opModeIsActive() && robot.areDriveMotorsBusy()) {
                idle();
            }

            robot.stopAllMotors();
        }
    }
}