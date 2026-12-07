package org.firstinspires.ftc.teamcode.Interfaces;

import com.qualcomm.robotcore.hardware.DcMotorSimple;

/// Interface for use in intake systems
public interface IntakeI {

    /**
     * sets the power intake runs at
     * @param power
     * speed of the motor/servo -1.0 - 1.0
     */
    void setPower(double power);

    /**
     * @return the power set by setPower
     */
    double getSetPower();

    /**
     * intake items
     */
    void intake();

    /**
     * remove stored items
     */
    void outtake();

    /**
     * stop intaking or outtaking
     */
    void stop();
}
