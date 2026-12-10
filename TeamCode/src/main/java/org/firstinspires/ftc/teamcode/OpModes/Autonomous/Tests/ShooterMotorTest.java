package org.firstinspires.ftc.teamcode.OpModes.Autonomous.Tests;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Implementations.AndroidLog;
import org.firstinspires.ftc.teamcode.Implementations.SystemTimeSource;
import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.Pathing.PID;
import org.firstinspires.ftc.teamcode.Pathing.PowerRampController;

import com.acmerobotics.dashboard.FtcDashboard;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

@Autonomous(name = "Shooter Motor Test", group = "Test")
public class ShooterMotorTest extends LinearOpMode {
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    @Override
    public void runOpMode() {
        Shooter shooter = new Shooter(hardwareMap);
        OpModeUtil util = new OpModeUtil(telemetry);

        util.changePIDDefaults(1, 1, 0);
        while (!opModeIsActive()) {
            util.PIDTuning(gamepad1);
        }
        shooter.pollenIntake.setPIDValues(util.kp, util.ki, util.kd);
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                shooter.nectarShooter.start();
            } else {
                shooter.nectarShooter.stop();
            }
            if (gamepad1.y) {
                shooter.nectarIntake.start();
            } else {
                shooter.nectarIntake.stop();
            }

            if (gamepad1.x) {
                shooter.pollenIntake.start();
            } else {
                shooter.pollenIntake.stop();
            }
            dashboardTelemetry.addData("Intake velocity", shooter.pollenIntake.getVelocity());
            dashboardTelemetry.update();
        }


    }
}
