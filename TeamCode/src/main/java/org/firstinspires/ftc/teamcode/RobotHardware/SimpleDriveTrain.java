package org.firstinspires.ftc.teamcode.RobotHardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

/// this class is used for a drive train without encoders or IMUs
public class SimpleDriveTrain {
    public DcMotor frontRight;
    public DcMotor frontLeft;
    public DcMotor backLeft;
    public DcMotor backRight;

    public SimpleDriveTrain(HardwareMap hardwareMap) {
        // Drive Motors
        // Names need to match configuration on driver hub
        frontLeft = hardwareMap.dcMotor.get("frontLeft");
        backLeft = hardwareMap.dcMotor.get("backLeft");
        frontRight = hardwareMap.dcMotor.get("frontRight");
        backRight = hardwareMap.dcMotor.get("backRight");


        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setFrontLeftPower(double power) {
        power = Math.min(power, 1.0);
        power = Math.max(power, -1.0);
        frontLeft.setPower(power);
    }

    public void setFrontRightPower(double power) {
        power = Math.min(power, 1.0);
        power = Math.max(power, -1.0);
        frontRight.setPower(power);

    }

    public void setBackLeftPower(double power) {
        power = Math.min(power, 1.0);
        power = Math.max(power, -1.0);
        backLeft.setPower(power);
    }

    public void setBackRightPower(double power) {
        power = Math.min(power, 1.0);
        power = Math.max(power, -1.0);
        backRight.setPower(power);
    }

    public double getFrontLeftPower() {
        return frontLeft.getPower();
    }

    public double getFrontRightPower() {
        return frontRight.getPower();
    }

    public double getBackLeftPower() {
        return backLeft.getPower();
    }

    public double getBackRightPower() {
        return backRight.getPower();
    }

    public void stopMotors() {
        setFrontLeftPower(0);
        setFrontRightPower(0);
        setBackLeftPower(0);
        setBackRightPower(0);
    }

    /**
     * Teleop program for driving the robot relative to the robot
     * @param robotX left and right inputs on a joystick
     * @param robotY up and down inputs on a joystick
     * @param rightStickX left and right inputs on other joystick
     * @param powerScale speed of the robot (defined by powerScaler usually)
     */
    public void driveRobotCentric(double robotX, double robotY,
                                  double rightStickX, // rightStickX rotates the robot
                                  double powerScale){

        double vectorSum = Math.abs(robotX) + Math.abs(robotY) + Math.abs(rightStickX);
        double denom = Math.max(vectorSum, 1.0);

        double frontLeftPower = (robotY - robotX + rightStickX) / denom;
        double backLeftPower = (robotY + robotX + rightStickX) / denom;
        double frontRightPower = (robotY - robotX - rightStickX) / denom;
        double backRightPower = (robotY + robotX - rightStickX) / denom;

        setFrontLeftPower(frontLeftPower * powerScale);
        setBackLeftPower(backLeftPower * powerScale);
        setBackRightPower(frontRightPower * powerScale);
        setFrontRightPower(backRightPower * powerScale);
    }
}
