package org.firstinspires.ftc.teamcode.OpModes.TeleOp.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

@TeleOp(group = "Test")
public class IntakeTest extends LinearOpMode {
    private Intake intake;
    private Shooter shooter;
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();
    private PinpointImpl imu;

    float deadZone = 0.35F;

    public void runOpMode() throws InterruptedException {
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);

        imu = new PinpointImpl(hardwareMap);
        imu.reset();

        sleep(300);
        waitForStart();


        while (opModeIsActive()) {
            if (gamepad1.x)
                intake.outtake();
            else if (gamepad1.b)
                intake.intake();
            else
                intake.stop();

            if (gamepad1.left_trigger > deadZone)
                shooter.startPollen();
            else
                shooter.stopPollen();
            if (gamepad1.right_trigger > deadZone)
                shooter.startNectar();
            else
                shooter.stopNectar();

            dashboardTelemetry.addData("Left Intake Power", intake.getLeftPower());
            dashboardTelemetry.addData("Right Intake Power", intake.getRightPower());
            dashboardTelemetry.update();
        }
    }
}


