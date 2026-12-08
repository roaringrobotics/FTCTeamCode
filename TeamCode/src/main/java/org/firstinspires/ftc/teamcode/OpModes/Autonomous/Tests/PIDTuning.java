package org.firstinspires.ftc.teamcode.OpModes.Autonomous.Tests;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Implementations.AndroidLog;
import org.firstinspires.ftc.teamcode.Implementations.SystemTimeSource;
import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.Pathing.PowerRampController;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.PinpointImpl;


/*
  Autonomous skeleton:
  - simple state machine (INIT -> DRIVE -> TURN -> ACTION -> IDLE -> DONE)
  - hardware placeholders (left/right drive motors)
  - timed transitions using ElapsedTime
  - helper methods to set/stop drive power
*/
@Autonomous(name = "PID Tuning", group = "Test")
public class PIDTuning extends LinearOpMode {

    private DriveTrain driveTrain;
    private PinpointImpl imu;
    private OpModeUtil util = new OpModeUtil(telemetry);

    // autonomous 30s timer
    private final ElapsedTime stateTimer = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {
        driveTrain = new DriveTrain(hardwareMap);
        imu = new PinpointImpl(hardwareMap);

        PowerRampController rampDrive = new PowerRampController(
                .1,
                new SystemTimeSource());
        // define PID controller starter values for PID testing
        double kpl = 0.05;
        double kil = 0;
        double kdl = 0.08;
        // PID controller values, for rotation
        double kpr = 1;
        double kir = 0;
        double kdr = 0;

        boolean isRed = false;


        double y = 0;
        double x = 0;
        double h = 0;
        double targetDistance = 0;
        double mirrorField = 1;
        String team;
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        imu.reset();

        double change = 0.01;

        // show init telemetry until start pressed
        while (!isStarted() && !isStopRequested()) {
            util.displaySide(gamepad1.optionsWasReleased());
            util.PIDTuning(gamepad1);
        }
    /* Notes for PID controller tuning
             Left bumper updates change value, to 0.1. Right bumper changes it back
             Up on D-pad increases linear PID values, down on D-pad decreases linear PID value
             Right on D-pad increases roatation PID values, left on D-pad decreases rotation PID values
             "Y / up" on controller sets value to change as, P
             "B / right" on controller sets value to change as, I
             "A / down" on controller sets value to change as, D
     */

        idle();
        // Start autonomous
        stateTimer.reset();

    }



}
