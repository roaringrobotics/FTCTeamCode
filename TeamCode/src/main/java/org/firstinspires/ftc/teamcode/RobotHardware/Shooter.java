package org.firstinspires.ftc.teamcode.RobotHardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Shooter {
    public ShooterMotor nectarIntake;
    public ShooterMotor pollenIntake;
    public ShooterMotor nectarShooter;
    public ShooterMotor pollenShooter;

    public Shooter(HardwareMap hardwareMap) {
        nectarIntake = new ShooterMotor(hardwareMap, "nectar intake");
        pollenIntake = new ShooterMotor(hardwareMap, "pollen intake");
        nectarShooter = new ShooterMotor(hardwareMap, "nectar shooter");
        pollenShooter = new ShooterMotor(hardwareMap, "pollen shooter");

        // Reverse shooter motors
        nectarShooter.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenShooter.setDirection(DcMotorSimple.Direction.REVERSE);

        // Default to BRAKE when power is zero
        nectarIntake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        nectarShooter.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        pollenIntake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        pollenShooter.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        // Reset encoder counts first (optional but recommended)
        nectarIntake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        nectarShooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        pollenIntake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        pollenShooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        // Switch to RUN_USING_ENCODER mode
        nectarIntake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        nectarShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        pollenIntake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        pollenShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // set default PID values
        nectarShooter.setPIDValues(350.0, 1.0, 1.0);
        nectarIntake.setPIDValues(1.0, 2.0, 5.0);
        pollenShooter.setPIDValues(1.0, 10.0, 0.0);
        pollenIntake.setPIDValues(150.0, 2.0, 0.0);

        // set default velocity
        nectarIntake.setDefaultVelocity(1100);
        pollenIntake.setDefaultVelocity(1130);
        nectarShooter.setDefaultVelocity(1100);
        pollenShooter.setDefaultVelocity(1130);
    }

    /**
     * set default velocity for nectar shooter
     * @param velocity velocity of the motor in ticks per second
     */
    public void setNectarDefaultVelocity(double velocity) {
        nectarIntake.setDefaultVelocity(velocity);
        nectarShooter.setDefaultVelocity(velocity);
    }

    /**
     * set default velocity for nectar shooter at desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void setNectarDefaultVelocity(double velocity, AngleUnit unit) {
        nectarIntake.setDefaultVelocity(velocity, unit);
        nectarShooter.setDefaultVelocity(velocity, unit);
    }

    /**
     * set default velocity for pollen shooter
     * @param velocity velocity of the motor in ticks per second
     */
    public void setPollenDefaultVelocity(double velocity) {
        pollenIntake.setDefaultVelocity(velocity);
        pollenShooter.setDefaultVelocity(velocity);
    }

    /**
     * set default velocity for pollen shooter at desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void setPollenDefaultVelocity(double velocity, AngleUnit unit) {
        pollenIntake.setDefaultVelocity(velocity, unit);
        pollenShooter.setDefaultVelocity(velocity, unit);
    }

    /**
     * start nectar shooter at default velocity
     */
    public void startNectar() {
        nectarIntake.start();
        nectarShooter.start();
    }

    /**
     * start pollen shooter at default velocity
     */
    public void startPollen() {
        pollenIntake.start();
        pollenShooter.start();
    }

    /**
     * start both pollen and nectar shooters at default velocity
     */
    public void startShooters() {
        startNectar();
        startPollen();
    }

    /**
     * set nectar shooter to a specific velocity
     * @param velocity velocity of the motor in ticks per second
     */
    public void setNectar(double velocity) {
        nectarIntake.setVelocity(velocity);
        nectarShooter.setVelocity(velocity);
    }

    /**
     * set nectar shooter to a specific velocity at a desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void setNectar(double velocity, AngleUnit unit) {
        nectarIntake.setVelocity(velocity, unit);
        nectarShooter.setVelocity(velocity, unit);
    }

    /**
     * set pollen shooter to a specific velocity
     * @param velocity velocity of the motor in ticks per second
     */
    public void setPollen(double velocity) {
        pollenIntake.setVelocity(velocity);
        pollenShooter.setVelocity(velocity);
    }

    /**
     * set pollen shooter to a specific velocity at a desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void setPollen(double velocity, AngleUnit unit) {
        pollenIntake.setVelocity(velocity, unit);
        pollenShooter.setVelocity(velocity, unit);
    }

    /**
     * set pollen and nectar shooters to a specific velocity
     * @param velocity velocity of the motors in ticks per second
     */
    public void setShooters(double velocity) {
        setNectar(velocity);
        setPollen(velocity);
    }

    /**
     * set pollen and nectar shooters to a specific velocity at a desired angle rate
     * @param velocity velocity of the motors in ticks per second
     * @param unit degrees or radians per second
     */
    public void setShooters(double velocity, AngleUnit unit) {
        setNectar(velocity, unit);
        setPollen(velocity, unit);
    }
    /**
     * stop nectar shooter
     */
    public void stopNectar() {
        nectarIntake.stop();
        nectarShooter.stop();
    }

    /**
     * stop pollen shooter
     */
    public void stopPollen() {
        pollenIntake.stop();
        pollenShooter.stop();
    }

    /**
     * stop pollen and nectar shooters
     */
    public void stopShooters() {
        stopNectar();
        stopPollen();
    }

    /// optimize shooter WIP
    public void startNectarOptimized() {
        /*

         */
    }

}
