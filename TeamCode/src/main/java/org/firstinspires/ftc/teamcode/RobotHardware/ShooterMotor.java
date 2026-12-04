package org.firstinspires.ftc.teamcode.RobotHardware;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.teamcode.Interfaces.ShooterI;

public class ShooterMotor implements ShooterI {
    private final DcMotorEx shooter;

    // default velocity
    private double velocity = 1000;
    // change angular rate for default velocity
    private enum AngularRate {
        TICKS_PER_SECOND,
        DEGREES_PER_SECOND,
        RADIANS_PER_SECOND
    }
    private AngularRate angularRate;

    public ShooterMotor(HardwareMap hwmap, String deviceName) {
        shooter = hwmap.get(DcMotorEx.class, deviceName);
        angularRate = AngularRate.TICKS_PER_SECOND;
    }

    @Override
    public void setMode(DcMotorEx.RunMode mode) {
        shooter.setMode(mode);
    }

    @Override
    public void setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior behavior) {
        shooter.setZeroPowerBehavior(behavior);
    }

    @Override
    public void setDirection(DcMotorEx.Direction direction) {
        shooter.setDirection(direction);
    }

    @Override
    public void setPIDValues(double kp, double ki, double kd) {
        shooter.setVelocityPIDFCoefficients(kp, ki, kd, 12); // value of f set to 12 as default
    }

    @Override
    public void setPIDFValues(double kp, double ki, double kd, double kf) {
        shooter.setVelocityPIDFCoefficients(kp, ki, kd, kf);
    }

    @Override
    public void setDefaultVelocity(double velocity) {
        this.velocity = velocity;
        angularRate = AngularRate.TICKS_PER_SECOND;
    }

    @Override
    public void setDefaultVelocity(double velocity, AngleUnit unit) {
        if (unit == AngleUnit.DEGREES)
            angularRate = AngularRate.DEGREES_PER_SECOND;
        else if (unit == AngleUnit.RADIANS)
            angularRate = AngularRate.RADIANS_PER_SECOND;
        this.velocity = velocity;

    }

    @Override
    public double getDefaultVelocity() {
        return this.velocity;
    }

    @Override
    public void start() {
        if (angularRate == AngularRate.TICKS_PER_SECOND)
            shooter.setVelocity(velocity);
        else if (angularRate == AngularRate.DEGREES_PER_SECOND)
            shooter.setVelocity(velocity, AngleUnit.DEGREES);
        else if (angularRate == AngularRate.RADIANS_PER_SECOND)
            shooter.setVelocity(velocity, AngleUnit.RADIANS);
    }

    public void stop() {
        shooter.setVelocity(0.0);
    }

    @Override
    public void setVelocity(double velocity) {
        shooter.setVelocity(velocity);
    }

    @Override
    public void setVelocity(double velocity, AngleUnit unit) {
        shooter.setVelocity(velocity, unit);
    }

    @Override
    public double getVelocity() {
        return shooter.getVelocity();
    }

    @Override
    public double getVelocity(AngleUnit unit) {
        return shooter.getVelocity(unit);
    }
}
