package org.firstinspires.ftc.teamcode.OpModes.TeleOp.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

@TeleOp(group = "Test")
public class IntakeTest extends LinearOpMode {
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    float deadZone = 0.35F;

    public void runOpMode() throws InterruptedException {
        Intake bottomIntake = new Intake(hardwareMap, "right bottom", "left bottom");
        Intake topIntake = new Intake(hardwareMap, "right top", "left top");
        Shooter shooter = new Shooter(hardwareMap);

        sleep(300);
        waitForStart();


        while (opModeIsActive()) {
            if (gamepad1.x) {
                bottomIntake.outtake();
                topIntake.outtake();
            } else if (gamepad1.b) {
                bottomIntake.intake();
                topIntake.intake();
            } else {
                bottomIntake.stop();
                topIntake.stop();
            }
//            if (gamepad1.dpad_up) {
//                bottomIntake.intake();
//            } else if (gamepad1.dpad_down) {
//                bottomIntake.outtake();
//            } else {
//                bottomIntake.stop();
//            }
//            if (gamepad1.dpad_left) {
//                topIntake.intake();
//            } else if (gamepad1.dpad_right) {
//                topIntake.outtake();
//            } else {
//                topIntake.stop();
//            }

            if (gamepad1.left_trigger > deadZone)
                shooter.startPollen();
            else
                shooter.stopPollen();
            if (gamepad1.right_trigger > deadZone)
                shooter.startNectar();
            else
                shooter.stopNectar();

            dashboardTelemetry.addData("Right bottom power", bottomIntake.rightServo.getPower());
            dashboardTelemetry.addData("Left bottom power", bottomIntake.leftServo.getPower());
            dashboardTelemetry.addData("Right top power", topIntake.rightServo.getPower());
            dashboardTelemetry.addData("Left top power", topIntake.leftServo.getPower());
            dashboardTelemetry.update();
        }
    }
}


