package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;

@Autonomous(name = "NoobieAuto5", group = "Test")
public class NoobieAuto5 extends LinearOpMode {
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
        double power = 0.5;
        // start autonomous movement
        driveTrain.driveToFieldCentric(18, 17, 0, power);
        sleep(5000);
        driveTrain.driveToFieldCentric(-7, 17, 0, power);
        driveTrain.driveToFieldCentric(-7,99, 0, power);
        driveTrain.driveToFieldCentric(-28, 99,-90, power);
    }

}