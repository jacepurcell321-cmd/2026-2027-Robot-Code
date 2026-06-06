package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.RobotHardware;

@Autonomous(name = "Blue Auto")
public class BlueAuto extends LinearOpMode {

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

            // Blue side strafe LEFT
            robot.encoderStrafe(-500, 0.5);

            while(opModeIsActive() && robot.areDriveMotorsBusy()) {
                idle();
            }

            robot.stopAllMotors();
        }
    }
}