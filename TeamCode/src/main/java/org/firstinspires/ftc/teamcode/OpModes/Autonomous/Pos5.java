package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;

@Autonomous(name = "Position 5")
public class Pos5 extends LinearOpMode {
    private DriveTrain driveTrain;
    private final ElapsedTime stateTimer = new ElapsedTime();
    private final OpModeUtil util = new OpModeUtil(telemetry);
    boolean isRed = false;

    @Override
    public void runOpMode() throws InterruptedException{
        DriveTrain driveTrain = new DriveTrain(hardwareMap);
        Shooter shooter = new Shooter(hardwareMap);
        Intake bottomIntake = new Intake(hardwareMap, "right bottom", "left bottom");
        Intake topIntake = new Intake(hardwareMap, "right top", "left top");

        driveTrain.imu.reset();
        sleep(500); // gives time for the imu to fully reset
        while (!isStarted() && !isStopRequested()) {
            isRed = util.switchSide(gamepad1.optionsWasReleased());
            util.displaySide(gamepad1.optionsWasReleased());
            idle();
        }

        stateTimer.reset();
        telemetry.addData("Status", "Started");
        telemetry.update();
        //set power level
        double power = 0.5;
        // start autonomous movement
        driveTrain.driveToFieldCentric(18, 17, 0, power);
        stateTimer.reset();
        while (stateTimer.milliseconds() < 5000) {
            topIntake.intake();
            shooter.startShooters();
        }
        shooter.stopShooters();
        topIntake.stop();
        driveTrain.driveToFieldCentric(-7, 17, 0, power);
        driveTrain.driveToFieldCentric(-28, 99,-90, power);
    }

}