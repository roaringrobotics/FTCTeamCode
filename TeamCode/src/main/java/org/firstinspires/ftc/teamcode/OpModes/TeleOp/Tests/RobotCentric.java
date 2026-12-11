package org.firstinspires.ftc.teamcode.OpModes.TeleOp.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import com.acmerobotics.dashboard.FtcDashboard;

// This code only contains code for robot centric drive
// no addons
@TeleOp(name = "Robot Centric Drive", group = "Test")
public class RobotCentric extends LinearOpMode {
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();

    public void runOpMode() throws InterruptedException {
        DriveTrain driveTrain = new DriveTrain(hardwareMap);
        OpModeUtil util = new OpModeUtil(telemetry);

        waitForStart();
        while (opModeIsActive()) {
            double powerScale = util.powerScaler(gamepad1.right_bumper, gamepad1.left_bumper);
            double fieldX = gamepad1.left_stick_x; // i do not know why these need to be negative
            double fieldY = gamepad1.left_stick_y;
            double rotate = gamepad1.right_stick_x;


            driveTrain.driveRobotCentric(fieldX, fieldY, rotate, powerScale);
        }
    }

}
