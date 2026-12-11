package org.firstinspires.ftc.teamcode.OpModes.TeleOp.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import com.acmerobotics.dashboard.FtcDashboard;

// This code only contains code for robot field drive
// no addons
@TeleOp(name = "Robot Field Drive", group = "Test")
public class FieldCentric extends LinearOpMode {
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    public void runOpMode() throws InterruptedException {
        DriveTrain driveTrain = new DriveTrain(hardwareMap);
        OpModeUtil util = new OpModeUtil(telemetry);

        driveTrain.imu.reset();
        waitForStart();
        while (opModeIsActive()) {
            double powerScale = util.powerScaler(gamepad1.right_bumper, gamepad1.left_bumper);
            double fieldX = gamepad1.left_stick_x;
            double fieldY = gamepad1.left_stick_y;
            double rotate = gamepad1.right_stick_x;


            driveTrain.driveFieldCentric(fieldX, fieldY, rotate, powerScale);
            if (gamepad1.options) {
                driveTrain.imu.reset();
            }
        }
    }

}
