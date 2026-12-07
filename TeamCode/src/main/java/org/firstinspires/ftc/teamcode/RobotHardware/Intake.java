// java
package org.firstinspires.ftc.teamcode.RobotHardware;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.ServoImpl;

import org.firstinspires.ftc.teamcode.Interfaces.IntakeI;

public class Intake implements IntakeI {
    public final CRServo rightServo;
    public final CRServo leftServo;

    // default power the intake runs at
    double power = 0.9; // I believe the code does not allow for 1.0 or -1.0 for some reason so it defaults to 0.9, at least for servos

    public Intake(HardwareMap hardwareMap) {
        rightServo = hardwareMap.get(CRServo.class, "right servo");
        leftServo = hardwareMap.get(CRServo.class, "left servo");

        leftServo.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void setPower(double power) {
        this.power = power;
    }

    /**
     * @return set power
     */
    @Override
    public double getSetPower() {
        return this.power;
    }

    /**
     * @return power from encoders
     */
    public double getRightPower() {
        return rightServo.getPower();
    }
    /**
     * @return power from encoders
     */
    public double getLeftPower() {
        return leftServo.getPower();
    }
    // def name_of_function(arguments):
    //      put code here

    /**
     * intake items
     */
    @Override
    public void intake() {
        rightServo.setPower(power);
        leftServo.setPower(power);
    }

    /**
     * remove items
     */
    @Override
    public void outtake() {
        rightServo.setPower(-power);
        leftServo.setPower(-power);
    }

    /**
     * stop intaking or outtaking
     */
    @Override
    public void stop() {
        rightServo.setPower(0.0);
        leftServo.setPower(0.0);
    }
}
