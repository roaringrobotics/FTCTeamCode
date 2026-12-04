package org.firstinspires.ftc.teamcode.RobotHardware;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Implementations.AndroidLog;

public class Shooter {
    private final DcMotorEx nectarIntakeMotor;
    private final DcMotorEx pollenIntakeMotor;
    private final DcMotorEx nectarShooterMotor;
    private final DcMotorEx pollenShooterMotor;
    public long lastTime;
    public double lastVelocity;
    public static final double TICKS_PER_REV = 2786.2;
    public static final double RPM_PER_TICKS = TICKS_PER_REV / 60;


    int ballsLaunched = 0;
    boolean empty = false;

    enum ShooterState {
        IDLE,
        SPINNING_UP,
        SHOOTING
    }
    private ShooterState ShooterState;
    private ShooterState lastShooterState;
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();


    public Shooter(HardwareMap hardwareMap, AndroidLog logIn) {
        // Nectar shooter set
        nectarIntakeMotor = hardwareMap.get(DcMotorEx.class, "nectar intake");
        nectarShooterMotor = hardwareMap.get(DcMotorEx.class, "nectar shooter");
        
        // Pollen shooter set
        pollenIntakeMotor = hardwareMap.get(DcMotorEx.class, "pollen intake");
        pollenShooterMotor = hardwareMap.get(DcMotorEx.class, "pollen shooter");

        ShooterState = ShooterState.IDLE;

        // Initialize servos (use hardware names configured in your robot config)
        //blueServo = hardwareMap.get(CRServo.class, "blueServo");
        //blackServo = hardwareMap.get(CRServo.class, "blackServo");

        // Reverse intake motor to match shooter motor
        nectarShooterMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenShooterMotor.setDirection(DcMotorSimple.Direction.REVERSE);


        // Default to BRAKE when power is zero
        nectarIntakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        nectarShooterMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        pollenIntakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        pollenShooterMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        // Reset encoder counts first (optional but recommended)
        nectarIntakeMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        nectarShooterMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        pollenIntakeMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        pollenShooterMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // Switch to RUN_USING_ENCODER mode
        nectarIntakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        nectarShooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        pollenIntakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        pollenShooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void updateKinematics(long currentTime) {
        lastTime = currentTime;
        lastVelocity = nectarIntakeMotor.getVelocity();
    }

    // velocity is set in ticks per second
    // GoBilda's 6000 RPM motor max ticks per second is 2800
    public void startNectarShooterMotor(double velocity) {
        nectarShooterMotor.setVelocity(velocity);
    }
    public void startNectarShooterMotor(double velocity, AngleUnit unit) {
        nectarShooterMotor.setVelocity(velocity, unit);
    }

    // velocity is set in ticks per second
    // GoBilda's 6000 RPM motor max ticks per second is 2800
    public void startNectarIntake(double velocity) {
        nectarIntakeMotor.setVelocity(velocity);
    }
    public void startPollenIntake(double velocity) {
        pollenIntakeMotor.setVelocity(velocity);
    }
    public void startNectarIntake(double velocity, AngleUnit unit) {
        nectarIntakeMotor.setVelocity(velocity, unit);
    }
    public void startPollenIntake(double velocity, AngleUnit unit) {
        pollenIntakeMotor.setVelocity(velocity, unit);
    }
    public void startNectarShooter(double velocity) {
        nectarIntakeMotor.setVelocity(velocity);
        nectarShooterMotor.setVelocity(velocity);
    }
    public void startNectarShooter() {
        double velocity = 1100;
        nectarIntakeMotor.setVelocity(velocity);
        nectarShooterMotor.setVelocity(velocity);
    }
    public void startPollenShooter(double velocity) {
        pollenIntakeMotor.setVelocity(velocity);
        pollenShooterMotor.setVelocity(velocity);
    }
    public void startPollenShooter() {
        double velocity = 1130;
        pollenIntakeMotor.setVelocity(velocity);
        pollenShooterMotor.setVelocity(velocity);
    }
    public void stopNectarShooter() {
        nectarIntakeMotor.setVelocity(0.0);
        nectarShooterMotor.setVelocity(0.0);
    }
    public void stopPollenShooter() {
        pollenIntakeMotor.setVelocity(0.0);
        pollenShooterMotor.setVelocity(0.0);
    }

    public double getNectarIntakeVelocity() {
        return nectarIntakeMotor.getVelocity();
    }
    public double getNectarShooterVelocity() {
        return nectarShooterMotor.getVelocity();
    }
    public double getPollenIntakeVelocity() {
        return pollenIntakeMotor.getVelocity();
    }
    public double getPollenShooterVelocity() {
        return pollenShooterMotor.getVelocity();
    }


    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior behavior) {
        nectarIntakeMotor.setZeroPowerBehavior(behavior);
        nectarShooterMotor.setZeroPowerBehavior(behavior);

        pollenIntakeMotor.setZeroPowerBehavior(behavior);
        pollenShooterMotor.setZeroPowerBehavior(behavior);
    }

    private void setRunMode(DcMotor.RunMode mode) {
        nectarIntakeMotor.setMode(mode);
        nectarShooterMotor.setMode(mode);

        pollenIntakeMotor.setMode(mode);
        pollenShooterMotor.setMode(mode);
    }

    public void setPidValues(double kp, double ki, double kd) {
        nectarIntakeMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
        nectarShooterMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);

        pollenIntakeMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
        pollenShooterMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
    }
    public void setPidNectarIntakeValues(double kp, double ki, double kd) {
        nectarIntakeMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
    }
    public void setPidNectarShooterValues(double kp, double ki, double kd) {
        nectarShooterMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
    }
    public void setPidPollenIntakeValues(double kp, double ki, double kd) {
        pollenIntakeMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
    }
    public void setPidPollenShooterValues(double kp, double ki, double kd) {
        pollenShooterMotor.setVelocityPIDFCoefficients(kp, ki, kd, 12);
    }
}

