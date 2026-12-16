package org.firstinspires.ftc.teamcode.RobotHardware;

import static java.lang.Thread.sleep;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Shooter {
    public ShooterMotor nectarIntake;
    public ShooterMotor pollenIntake;
    public ShooterMotor nectarShooter;
    public ShooterMotor pollenShooter;

    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    private final ElapsedTime stateTimer = new ElapsedTime();

    public Shooter(HardwareMap hardwareMap) {
        nectarIntake = new ShooterMotor(hardwareMap, "nectar intake");
        pollenIntake = new ShooterMotor(hardwareMap, "pollen intake");
        nectarShooter = new ShooterMotor(hardwareMap, "nectar shooter");
        pollenShooter = new ShooterMotor(hardwareMap, "pollen shooter");

        // Reverse shooter motors
        nectarShooter.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenIntake.setDirection(DcMotorSimple.Direction.REVERSE);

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
        pollenShooter.setPIDValues(150.0, 2.0, 0.0);
        pollenIntake.setPIDValues(1.0, 1.0, 0.0);

        // set default velocity
        nectarIntake.setDefaultVelocity(1100);
        pollenIntake.setDefaultVelocity(1000);
        nectarShooter.setDefaultVelocity(1100);
        pollenShooter.setDefaultVelocity(1000);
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
    public void startNectar(double velocity) {
        nectarIntake.start(velocity);
        nectarShooter.start(velocity);
    }

    /**
     * set nectar shooter to a specific velocity at a desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void startNectar(double velocity, AngleUnit unit) {
        nectarIntake.start(velocity, unit);
        nectarShooter.start(velocity, unit);
    }

    /**
     * set pollen shooter to a specific velocity
     * @param velocity velocity of the motor in ticks per second
     */
    public void startPollen(double velocity) {
        pollenIntake.start(velocity);
        pollenShooter.start(velocity);
    }

    /**
     * set pollen shooter to a specific velocity at a desired angle rate
     * @param velocity velocity of the motor at desired angle rate
     * @param unit degrees or radians per second
     */
    public void startPollen(double velocity, AngleUnit unit) {
        pollenIntake.start(velocity, unit);
        pollenShooter.start(velocity, unit);
    }

    /**
     * set pollen and nectar shooters to a specific velocity
     * @param velocity velocity of the motors in ticks per second
     */
    public void startShooters(double velocity) {
        startNectar(velocity);
        startPollen(velocity);
    }

    /**
     * set pollen and nectar shooters to a specific velocity at a desired angle rate
     * @param velocity velocity of the motors in ticks per second
     * @param unit degrees or radians per second
     */
    public void startShooters(double velocity, AngleUnit unit) {
        startNectar(velocity, unit);
        startPollen(velocity, unit);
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

    /// used in TeleOp OpModes
    private void optimizedShooting(ShooterMotor intake, ShooterMotor shooter) {
        shooter.start();
//        stateTimer.reset();
//        if (stateTimer.milliseconds() >= 3000) {
//            shooter.stop();
//            intake.stop();
//        }
        if (shooter.getVelocity() >= shooter.getDefaultVelocity()) {
            intake.start();
        }

        dashboardTelemetry.addData("Shooter Velocity", shooter.getVelocity());
        dashboardTelemetry.addData("Intake Velocity", intake.getVelocity());
        dashboardTelemetry.update();
    }

    /// used in autonomous OpModes
    private void optimizedShooting(double allottedTime, ShooterMotor intake, ShooterMotor shooter) throws InterruptedException {
        int ballsShoot = 0;
        double preVelocity = shooter.getVelocity();

        stateTimer.reset();
        while (ballsShoot < 4 && stateTimer.milliseconds() < allottedTime) { // we will never have more than 4 balls as it would be a penalty
            double curVelocity = shooter.getVelocity();
            double velocityDif = preVelocity - curVelocity;
            preVelocity = shooter.getVelocity();

            shooter.start();
            if (shooter.getVelocity() >= shooter.getDefaultVelocity()) {
                intake.start();
            }
            if (velocityDif >= 100) {
                ballsShoot++;
            }

            dashboardTelemetry.addData("Shooter Velocity", shooter.getVelocity());
            dashboardTelemetry.addData("Intake Velocity", intake.getVelocity());
            dashboardTelemetry.addData("Balls shot", ballsShoot);
            dashboardTelemetry.update();
            sleep(50);
        }
    }

    /**
     * method to only start intake motor until it reaches a certain speed.
     * used only in TeleOp
     * @throws InterruptedException
     */
    public void startNectarTeleOp() throws InterruptedException {
        optimizedShooting(nectarIntake, nectarShooter);
    }

    /**
     * method to only start intake motor until it reaches a certain speed.
     * used only in TeleOp
     * @throws InterruptedException
     */
    public void startPollenTeleOp() throws InterruptedException {
        optimizedShooting(pollenIntake, pollenShooter);
    }

    /**
     * method to only start intake motor until it reaches a certain speed
     * @param allottedTime the amount of time in milliseconds we allow the robot to shoot
     * @throws InterruptedException
     */
    public void startNectarAuto(double allottedTime) throws InterruptedException {
        optimizedShooting(allottedTime, nectarIntake, nectarShooter);
    }

    /**
     * method to only start intake motor until it reaches a certain speed
     * @param allottedTime the amount of time in milliseconds we allow the robot to shoot
     * @throws InterruptedException
     */
    public void startPollenAuto(double allottedTime) throws InterruptedException {
        optimizedShooting(allottedTime, pollenIntake, pollenShooter);
    }

    /**
     * method to only start intake motor until it reaches a certain speed.
     * allows the robot 3 seconds to shoot
     * @throws InterruptedException
     */
    public void startNectarAuto() throws InterruptedException {
        startNectarAuto(3000);
    }

    /**
     * method to only start intake motor until it reaches a certain speed.
     * allows the robot 3 seconds to shoot
     * @throws InterruptedException
     */
    public void startPollenAuto() throws InterruptedException {
        startPollenAuto(3000);
    }

    /**
     * method to only start intake motor until it reaches a certain speed
     * @param allottedTime the amount of time in milliseconds we allow the robot to shoot
     * @throws InterruptedException
     */
    public void startShootersAuto(double allottedTime) throws InterruptedException {
        startNectarAuto(allottedTime);
        startPollenAuto(allottedTime);
    }

    /**
     * method to only start intake motor until it reaches a certain speed
     * allows the robot 3 seconds to shoot
     * @throws InterruptedException
     */
    public void startShootersAuto() throws InterruptedException {
        startNectarAuto();
        startPollenAuto();
    }
}
