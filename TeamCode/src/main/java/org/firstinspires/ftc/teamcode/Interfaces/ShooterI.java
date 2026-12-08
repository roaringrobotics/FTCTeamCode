package org.firstinspires.ftc.teamcode.Interfaces;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

/// Interface for using DcMotorEx as shooter motors
public interface ShooterI {

    /**
     * set motor mode
     * @param mode
     * always set to RUN_USING_ENCODER for shooter motors
     */
    void setMode(DcMotor.RunMode mode);

    /**
     * sets how the motor behaves at power level 0.0
     * @param behavior
     * always set to BRAKE for shooter motors
     */
    void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior);

    /**
     * reverses or forwards the direction of the motor
     * @param direction
     * REVERSE or FORWARD
     */
    void setDirection(DcMotorSimple.Direction direction);

    /**
     * set PID values for motor, f defaults to 12
     * @param kp
     * proportional for slowing down to reach desired velocity
     * @param ki
     * integral for keeping motor at steady velocity
     * @param kd
     * derivative for reaching set point accurately
     */
    void setPIDValues(double kp, double ki, double kd);

    /**
     * set PID values for motor, f defaults to 12
     * @param kp
     * proportional for slowing down to reach desired velocity
     * @param ki
     * integral for keeping motor at steady velocity
     * @param kd
     * derivative for reaching set point accurately
     * @param kf
     *  feed-forward for calculating voltage in GoBilda motors
     */
    void setPIDFValues(double kp, double ki, double kd, double kf);

    /**
     * sets the velocity the motor defaults to
     * @param velocity
     * velocity defaults to ticks per second
     */
    void setDefaultVelocity(double velocity);

    /**
     * sets the velocity the motor defaults to with desired angle unit rate
     * @param velocity
     * @param unit
     * DEGREES or RADIANS
     */
    void setDefaultVelocity(double velocity, AngleUnit unit);

    /**
     * @return default velocity
     */
    double getDefaultVelocity();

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
     * @param velocity
     * velocity defaults to ticks per second
     */
    void setVelocity(double velocity);

    /**
     * sets the velocity of the motor with desired angle unit rate
     * @param velocity
     * @param unit
     * DEGREES or RADIANS
     */
    void setVelocity(double velocity, AngleUnit unit);

    /**
     * @return velocity off encoders
     */
    double getVelocity();

    /**
     * @param unit
     * DEGREES or RADIANS
     * @return velocity off encoders with desired angle rate
     */
    double getVelocity(AngleUnit unit);
}
