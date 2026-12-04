package org.firstinspires.ftc.teamcode.OpModes.Autonomous.Tests;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Implementations.AndroidLog;
import org.firstinspires.ftc.teamcode.Implementations.SystemTimeSource;
import org.firstinspires.ftc.teamcode.Pathing.PID;
import org.firstinspires.ftc.teamcode.Pathing.PowerRampController;

import com.acmerobotics.dashboard.FtcDashboard;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

@Autonomous(name = "Shooter Motor Test", group = "Test")
public class ShooterMotorTest extends LinearOpMode {
    private Shooter shooter;
    private final AndroidLog log = new AndroidLog();

    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    @Override
    public void runOpMode() {
        shooter = new Shooter(hardwareMap);

        PID pid = new PID(0.5, 0, 0);
        PID pidRotate = new PID(0.02, 0, 0);
        PowerRampController rampDrive = new PowerRampController(
                .1,
                new SystemTimeSource());

        double y = 0;
        double x = 0;
        double h = 0;

        // PID tuning values
        double kps = 1.0;
        double kis = 2.0;
        double kds = 0.0;
        double change = 1;

        double targetDistance = 0;


        // show init telemetry until start pressed
        while (!isStarted() && !isStopRequested()) {
            telemetry.addData("Hint", "Waiting for start - update sensors/vision here");

            // Changing PID values on driver hub
            if (gamepad2.rightBumperWasPressed()) {
                change *= 0.1;
            } else if (gamepad2.leftBumperWasPressed()) {
                change *= 10;
            }
            if (gamepad2.a && gamepad2.dpadUpWasReleased()) {
                kds += change;
            } else if (gamepad2.a && gamepad2.dpadDownWasPressed()) {
                kds -= change;
            } else if (gamepad2.b && gamepad2.dpadUpWasReleased()) {
                kis += change;
            } else if (gamepad2.b && gamepad2.dpadDownWasPressed()) {
                kis -= change;
            } else if (gamepad2.y && gamepad2.dpadUpWasReleased()) {
                kps += change;
            } else if (gamepad2.y && gamepad2.dpadDownWasPressed()) {
                kps -= change;
            }

            telemetry.addData("PID Values", "kp: %.5f ki: %.5f kd: %.5f", kps, kis, kds);
            telemetry.addData("PID Change", change);
            telemetry.update();

            // Working PID values for each shooter motor
            shooter.setPidNectarShooterValues(350.0, 1.0, 1.0);
            shooter.setPidNectarIntakeValues(1.0, 2.0, 5.0);
            shooter.setPidPollenShooterValues(1.0, 10.0, 0.0);
            shooter.setPidPollenIntakeValues(150.0, 2.0, 0.0);
        }

        // Start autonomous
//        while (!isStopRequested()) {
//            shooter.startNectarShooter(1100);
//            shooter.startNectarIntakeMotor(1100);
////            if (gamepad2.right_bumper) {
////                shooter.startShooterMotor(-45);
////                shooter.startIntakeMotor(45);
////            }
////            else if (gamepad2.right_trigger > 0.25) {
////                shooter.startIntakeMotor(45);
////            }
////            else if (gamepad2.left_trigger > 0.25) {
////                shooter.startShooterMotor(-45);
////            }
////            else {
////                shooter.startShooterMotor(0);
////                shooter.startIntakeMotor(0);
////            }
//            dashboardTelemetry.addData("Shooter Motor", shooter.getNectarShooterVelocity());
//            dashboardTelemetry.addData("Intake Motor", shooter.getNectarIntakeVelocity());
//            dashboardTelemetry.update();
//        }
        while (!isStopRequested()) {
            shooter.startPollenShooterMotor(1130);
            shooter.startPollenIntakeMotor(1130);
//            if (gamepad2.right_bumper) {
//                shooter.startShooterMotor(-45);
//                shooter.startIntakeMotor(45);
//            }
//            else if (gamepad2.right_trigger > 0.25) {
//                shooter.startIntakeMotor(45);
//            }
//            else if (gamepad2.left_trigger > 0.25) {
//                shooter.startShooterMotor(-45);
//            }
//            else {
//                shooter.startShooterMotor(0);
//                shooter.startIntakeMotor(0);
//            }
            dashboardTelemetry.addData("Shooter Motor", shooter.getPollenShooterVelocity());
            dashboardTelemetry.addData("Intake Motor", shooter.getPollenIntakeVelocity());
            dashboardTelemetry.update();
        }
    }
}
