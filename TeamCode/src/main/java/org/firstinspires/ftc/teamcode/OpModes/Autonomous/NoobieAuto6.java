package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;

@Autonomous(name = "NoobieAuto6", group = "Test")
public class NoobieAuto6 extends LinearOpMode {

    private DriveTrain driveTrain;
    private final ElapsedTime stateTimer = new ElapsedTime();
    @Override
    public void runOpMode() throws InterruptedException {

        driveTrain = new DriveTrain(hardwareMap);
        boolean isRed = false;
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
        driveTrain.imu.reset();
        sleep(300);
        telemetry.addData("Status", "Started");
        telemetry.update();
        // Start autonomous
        double power = 0.5;
        driveTrain.driveToFieldCentric(-4, 17, 0, power);
        //shoot here
        sleep(5000);
        driveTrain.driveToFieldCentric(-30, 17, 0, power);
        driveTrain.driveToFieldCentric(-30, 88, -90, power);
        driveTrain.driveToFieldCentric(-45, 88, -90, power);
    }
}
