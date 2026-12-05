package org.firstinspires.ftc.teamcode.OpModes.Autonomous.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Pathing.TuningOpModes.Drive;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;

@Autonomous(name = "NoobieAutoTest", group = "Test")
public class NoobieAutoTest extends LinearOpMode {
    private DriveTrain driveTrain;
    private PinpointImpl imu;
    private final ElapsedTime stateTimer = new ElapsedTime();
    @Override
    public void runOpMode() throws InterruptedException{
        driveTrain = new DriveTrain(hardwareMap);
        imu = new PinpointImpl(hardwareMap);
        boolean isRed = false;
        String team;
        imu.reset();
        while (!isStarted() && !isStopRequested()) {
            telemetry.addData("Status", "Initialized");

            if (gamepad2.optionsWasPressed()) {
                isRed = !isRed;
            }
            if (isRed) {
                team = "Red Side";
            } else {
                team = "Blue Side";
            }

            telemetry.addData("Side", team);
            telemetry.update();
            idle();
        }
        stateTimer.reset();
        telemetry.addData("Status", "Started");
        telemetry.update();
        //set power level
        double power = 0.25;
        // start autonomous movement
        driveTrain.driveToFieldCentric(18, 17, 0, power);
        sleep(1500);
        driveTrain.driveToFieldCentric(-6, 17, 0, power);
    }

}
