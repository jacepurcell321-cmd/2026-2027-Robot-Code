package org.firstinspires.ftc.teamcode.hardware;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
/** Configuration File
 * Control Hub:
 * Port 00: leftFront
 * Port 01: leftRear
 * Port 02: rightFront
 * Port 03: rightRear
 * Servo 00:
 * Servo 01:
 * Servo 02:
 * Servo 03:
 * Servo 04:
 * Servo 05:
 * Expansion Hub:
 * Port 00:
 * Port 01:
 * Port 02:
 * Servo 00:
 * Servo 01:
 * Servo 02:
 * Servo 03:
 * Digital 1:
 */
public class RobotHardware {
    // Drive Motors
    private  DcMotor leftFront = null;
    private  DcMotor leftRear = null;
    private  DcMotor rightFront = null;
    private  DcMotor rightRear = null;


    // State tracking
    private static boolean isZeroed = false;
    private double drivePower = 0.5;
    private HardwareMap hwMap = null;
    private ElapsedTime period = new ElapsedTime();

    /**
     * Initialize standard Hardware interfaces
     */
    public void init(HardwareMap ahwMap) {
        hwMap = ahwMap;

        try {
            initializeDriveMotors();
            setAllMotorsZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        } catch (Exception e) {
            throw new RuntimeException("Error initializing hardware: " + e.getMessage());
        }
    }

    /**
     * Initialize drive motors
     */
    public void initializeDriveMotors() {
        leftFront = hwMap.get(DcMotor.class, "leftFront");
        leftRear = hwMap.get(DcMotor.class, "leftRear");
        rightFront = hwMap.get(DcMotor.class, "rightFront");
        rightRear = hwMap.get(DcMotor.class, "rightRear");

        leftFront.setDirection(DcMotor.Direction.FORWARD);
        leftRear.setDirection(DcMotor.Direction.FORWARD);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightRear.setDirection(DcMotor.Direction.REVERSE);

        setDriveMotorsMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    /**
     * Drive system control methods
     */
    public void setDrivePower(double power) {
        this.drivePower = power;
    }

    public void mecanumDrive(double x, double y, double turn) {
        double theta = Math.atan2(y, x);
        double power = Math.hypot(x, y);

        double sin = Math.sin(theta - Math.PI / 4);
        double cos = Math.cos(theta - Math.PI / 4);
        double max = Math.max(Math.abs(sin), Math.abs(cos));

        double leftFrontPower = (power * cos / max + turn);
        double rightFrontPower = (power * sin / max - turn);
        double leftRearPower = (power * sin / max + turn);
        double rightRearPower = (power * cos / max - turn);

        // Normalize powers if they exceed 1.0
        if (((power + Math.abs(turn)) * drivePower) > 1) {
            double scale = power + Math.abs(turn);
            leftFrontPower /= scale;
            rightFrontPower /= scale;
            leftRearPower /= scale;
            rightRearPower /= scale;
        }

        // Apply drive power scaling and set motor powers
        leftFront.setPower(leftFrontPower * drivePower);
        rightFront.setPower(rightFrontPower * drivePower);
        leftRear.setPower(leftRearPower * drivePower);
        rightRear.setPower(rightRearPower * drivePower);
    }
    public void setDriveMotorsMode(DcMotor.RunMode mode) {
        leftFront.setMode(mode);
        leftRear.setMode(mode);
        rightFront.setMode(mode);
        rightRear.setMode(mode);
    }

    public void setAllMotorsMode(DcMotor.RunMode mode) {
        setDriveMotorsMode(mode);
    }

    public void setAllMotorsZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior) {
        leftFront.setZeroPowerBehavior(behavior);
        leftRear.setZeroPowerBehavior(behavior);
        rightFront.setZeroPowerBehavior(behavior);
        rightRear.setZeroPowerBehavior(behavior);
    }
    public void stopAllMotors() {
        leftFront.setPower(0);
        leftRear.setPower(0);
        rightFront.setPower(0);
        rightRear.setPower(0);
    }
    /**
     * Drive to position - Used in autonomous mode
     */
    public void encoderDrive(int ticks, double power) {

        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftRear.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightRear.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFront.setTargetPosition(ticks);
        rightFront.setTargetPosition(ticks);
        leftRear.setTargetPosition(ticks);
        rightRear.setTargetPosition(ticks);

        leftFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftFront.setPower(power);
        rightFront.setPower(power);
        leftRear.setPower(power);
        rightRear.setPower(power);
    }
    public void encoderStrafe(int ticks, double power) {

        leftFront.setTargetPosition(ticks);
        rightFront.setTargetPosition(-ticks);
        leftRear.setTargetPosition(-ticks);
        rightRear.setTargetPosition(ticks);

        leftFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftFront.setPower(power);
        rightFront.setPower(power);
        leftRear.setPower(power);
        rightRear.setPower(power);
    }
    public void encoderTurn(int ticks, double power) {

        leftFront.setTargetPosition(ticks);
        leftRear.setTargetPosition(ticks);

        rightFront.setTargetPosition(-ticks);
        rightRear.setTargetPosition(-ticks);

        leftFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightRear.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftFront.setPower(power);
        rightFront.setPower(power);
        leftRear.setPower(power);
        rightRear.setPower(power);
    }

    /**
     * Check if drive motors are busy
     */
    public boolean areDriveMotorsBusy() {
        return leftFront.isBusy() && rightFront.isBusy() &&
                leftRear.isBusy() && rightRear.isBusy();
    }
}
