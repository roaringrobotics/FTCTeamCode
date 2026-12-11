package org.firstinspires.ftc.teamcode.OpModes;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/// class for utilities we use in most OpModes
public class OpModeUtil {
    public boolean isRed = false;

    // base PID values
    public double kp = 1.0;
    public double ki = 0.0;
    public double kd = 0.0;
    public double change = 1.0;

    private final Telemetry telemetry;

    public OpModeUtil(Telemetry telemetry) {
        this.telemetry = telemetry;
    }

    /**
     * switches isRed to !isRed for driveTrain functions
     * OpModeUtil defaults isRed to false
     * @param gamepadBoolean the button to press on the controller to change side
     * @return isRed
     */
    public boolean switchSide(boolean gamepadBoolean) {
        if (gamepadBoolean) {
            isRed = !isRed;
        }
        return isRed;
    }

    /**
     * displays Red Side or Blue Side depending on isRed
     * use this class or switchSide method to grab isRed for driveTrain functions
     * @param gamepadBoolean the button to press on the controller to change side
     */
    public void displaySide(boolean gamepadBoolean) {
        isRed = switchSide(gamepadBoolean);

        String team;
        if (isRed) {
            team = "Red Side";
        } else {
            team = "Blue Side";
        }
        telemetry.addData("Side", team);
        telemetry.update();
    }

    /**
     * changes the defaults for efficient PID tuning
     * @param kp
     * @param ki
     * @param kd
     */
    public void changePIDDefaults(double kp, double ki, double kd) {
        this.kp = kp;
        this.ki = ki;
        this.kd = kd;
    }

    /**
     * for tuning PID without needing to send code
     * use this class to grab the PID values
     * displays PID values on driver hub
     * @param gamepad gamepad1 input or gamepad2 input
     */
    public void PIDTuning(Gamepad gamepad) {
        if (gamepad.rightBumperWasPressed()) {
            change *= 0.1;
        } else if (gamepad.leftBumperWasPressed()) {
            change *= 10;
        }

        // linear PID value changing during initialization
        if (gamepad.a && gamepad.dpadUpWasReleased()) {
            kd += change;
        } else if (gamepad.a && gamepad.dpadDownWasPressed()) {
            kd -= change;
        } else if (gamepad.b && gamepad.dpadUpWasReleased()) {
            ki += change;
        } else if (gamepad.b && gamepad.dpadDownWasPressed()) {
            ki -= change;
        } else if (gamepad.y && gamepad.dpadUpWasReleased()) {
            kp += change;
        } else if (gamepad.y && gamepad.dpadDownWasPressed()) {
            kp -= change;
        }
        telemetry.addData("PID Values", "kp: %.5f ki: %.5f kd: %.5f", kp, ki, kd);
        telemetry.addData("PID Change", change);
        telemetry.update();
    }

    /**
     * method to return a power level based upon a gamepad input.
     * used for TeleOp.
     * @param fullSpeed gamepad input for full speed
     * @param quarterSpeed gamepad input for quarter speed
     * @return power level
     */
    public double powerScaler(boolean fullSpeed, boolean quarterSpeed) {
        double powerScale;
        if (fullSpeed) {
            powerScale = 1.0;
        } else if (quarterSpeed) {
            powerScale = 0.25;
        } else {
            powerScale = 0.5;
        }
        return powerScale;
    }


}
