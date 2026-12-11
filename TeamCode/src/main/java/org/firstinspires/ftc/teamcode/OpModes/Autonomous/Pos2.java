package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

// This class had no position number, so it is marked as two for now
/// @BioBuzz
@Autonomous(name = "Position 2")
public class Pos2 extends LinearOpMode {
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
        telemetry.update();

        // Start autonomous
        driveTrain.driveToFieldCentric(63.5, 24, 90, power, util.isRed);
        driveTrain.driveToFieldCentric(63.5, 48, 90, power, util.isRed);
        topIntake.intake();
        shooter.startPollenOptimized();
        shooter.stopShooters();
        topIntake.stop();
        driveTrain.driveToFieldCentric(63.5, 24, 90, power, util.isRed);
        driveTrain.driveToFieldCentric(-8.5, 3, 0, power, util.isRed);
    }
}
