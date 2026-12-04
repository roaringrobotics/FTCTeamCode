package org.firstinspires.ftc.teamcode.Interfaces;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/// Interface for using DcMotorEx as shooter motors
public interface ShooterI {

    void setMode(DcMotor.RunMode mode);

    void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior);

    void setDirection(DcMotorSimple.Direction direction);

    void setPIDValues(double kp, double ki, double kd);

    void setPIDFValues(double kp, double ki, double kd, double kf);

    /**
     * sets the velocity the motor defaults to
     * velocity defaults to ticks per second
     * @param velocity
     */
    void setDefaultVelocity(double velocity);

    /**
     * sets the velocity the motor defaults to with desired angle unit rate
     * @param velocity
     * @param unit
     */
    void setDefaultVelocity(double velocity, AngleUnit unit);

    /**
     * sets the motor to default velocity
     */
    void start();

    /**
     * stops the motors
     */
    void stop();

    /**
     * sets the velocity of the motor
     * velocity defaults to ticks per second
     * @param velocity
     */
    void setVelocity(double velocity);

    /**
     * sets the velocity of the motor
     * with desired angle unit rate
     * @param velocity
     * @param unit
     */
    void setVelocity(double velocity, AngleUnit unit);

    double getVelocity();

    double getVelocity(AngleUnit unit);
}
