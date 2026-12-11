package org.firstinspires.ftc.teamcode.OpModes.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Implementations.AndroidLog;
import org.firstinspires.ftc.teamcode.Implementations.SystemTimeSource;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;

import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

    @TeleOp
    public class TeleOpBiobuzz extends LinearOpMode {
        FtcDashboard dashboard = FtcDashboard.getInstance();
        Telemetry dashboardTelemetry = dashboard.getTelemetry();


        float deadZone = 0.35F;

        public void runOpMode() throws InterruptedException {
            DriveTrain driveTrain = new DriveTrain(hardwareMap);
            Intake bottomIntake = new Intake(hardwareMap, "right bottom", "left bottom");
            Intake topIntake = new Intake(hardwareMap, "right top", "left top");
            Shooter shooter = new Shooter(hardwareMap);

            driveTrain.imu.reset();
            sleep(300);
            waitForStart();

            while (opModeIsActive()) {
                double fieldX = gamepad1.left_stick_x;
                double fieldY = gamepad1.left_stick_y;
                double rotate = gamepad1.right_stick_x;
                double powerScale = driveTrain.powerScaler(gamepad1.right_bumper, gamepad1.left_bumper);

                driveTrain.driveFieldCentric(fieldX, fieldY, rotate, powerScale);

                if (gamepad1.options) {
                    driveTrain.imu.reset();
                }

                if (gamepad1.x) {
                    topIntake.outtake();
                    bottomIntake.outtake();
                }
                else if (gamepad1.b) {
                    topIntake.intake();
                    bottomIntake.outtake();
                }
                else {
                    topIntake.stop();
                    bottomIntake.stop();
                }

                if (gamepad2.left_trigger > deadZone)
                    shooter.startPollen();
                else
                    shooter.stopPollen();
                if (gamepad2.right_trigger > deadZone)
                    shooter.startNectar();
                else
                    shooter.stopNectar();
            }
        }
}
