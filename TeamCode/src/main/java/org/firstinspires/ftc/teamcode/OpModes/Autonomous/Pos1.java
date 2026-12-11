package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;

import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

/// @BioBuzz
@Autonomous(name = "Position 1")
public class Pos1 extends LinearOpMode {
    private final ElapsedTime stateTimer = new ElapsedTime();
    private final OpModeUtil util = new OpModeUtil(telemetry);
    double power = 0.5;

    @Override
    public void runOpMode() throws InterruptedException {
        DriveTrain driveTrain = new DriveTrain(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);
        Intake bottomIntake = new Intake(hardwareMap, "right bottom", "left bottom");
        Intake topIntake = new Intake(hardwareMap, "right top", "left top");

        driveTrain.imu.reset();
        sleep(300); // gives time for the imu to fully reset
        while (!isStarted() && !isStopRequested()) {
            util.displaySide(gamepad1.optionsWasReleased());
            idle();
        }

        stateTimer.reset();
        telemetry.addData("Status", "Started");

        // Start autonomous
        driveTrain.driveToFieldCentric(0, 20, -33.15, power, util.isRed);
        driveTrain.driveToFieldCentric(6.25, 107.75, -180, power, util.isRed);
        topIntake.intake();
        shooter.startPollenOptimized();

    }
}
