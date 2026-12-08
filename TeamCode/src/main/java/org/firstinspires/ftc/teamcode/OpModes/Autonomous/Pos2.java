package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;

// This class had no position number, so it is marked as two for now
@Autonomous(name = "Position 2")
public class Pos2 extends LinearOpMode {
    private final ElapsedTime stateTimer = new ElapsedTime();
    boolean isRed = false;

    @Override
    public void runOpMode() throws InterruptedException {
        DriveTrain driveTrain = new DriveTrain(hardwareMap);

        String team;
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

        // Start autonomous
        double power = 0.5;
        driveTrain.driveToFieldCentric(63.5, 24, 90, power);
        driveTrain.driveToFieldCentric(63.5, 48, 90, power);


        sleep(5000);
        driveTrain.driveToFieldCentric(63.5, 24, 90, power);
        driveTrain.driveToFieldCentric(3, 3, 0, power);
        driveTrain.driveToFieldCentric(-8.5, 3, 0, power);
    }
}
