package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;

@Autonomous(name = "NoobieAuto1", group = "Test")
public class NoobieAuto1 extends LinearOpMode {
    private DriveTrain driveTrain;
    private PinpointImpl imu;
    private final ElapsedTime stateTimer = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        driveTrain = new DriveTrain(hardwareMap);
        imu = new PinpointImpl(hardwareMap);
        boolean isRed = false;
        String team;
        imu.reset();
        sleep(500);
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
            telemetry.update();
            idle();
        }
        stateTimer.reset();
        telemetry.addData("Status", "Started");
        //set power level
        double power = 0.5;
        // start autonomous movement
        driveTrain.driveToFieldCentric(0, 20, -33.15, power);
        imu.reset();
        sleep(500);
        driveTrain.driveToFieldCentric(6.25, 107.75, -180, power);
        sleep(5000);
    }
}
