package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.acmerobotics.dashboard.FtcDashboard;

import org.firstinspires.ftc.teamcode.OpModes.OpModeUtil;
import org.firstinspires.ftc.teamcode.RobotHardware.DriveTrain;
import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.Shooter;
import org.firstinspires.ftc.robotcore.external.Telemetry;

@Autonomous(name = "Position 6")
public class Pos6 extends LinearOpMode {

    private DriveTrain driveTrain;
    FtcDashboard dashboard = FtcDashboard.getInstance();
    Telemetry dashboardTelemetry = dashboard.getTelemetry();
    private final ElapsedTime stateTimer = new ElapsedTime();
    private final OpModeUtil util = new OpModeUtil(telemetry);
    boolean isRed = false;

    @Override
    public void runOpMode() throws InterruptedException {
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
            idle();

        stateTimer.reset();
        telemetry.addData("Status", "Started");
        telemetry.update();
        // Start autonomous
        double power = 0.5;
        driveTrain.driveToFieldCentric(-4, 19, 0, power);
        stateTimer.reset();
        while (stateTimer.milliseconds() < 5000) {
            topIntake.intake();
            shooter.startPollenOptimized();
            dashboardTelemetry.addData("Pollen Velocity", shooter.pollenShooter.getVelocity());
            dashboardTelemetry.update();
        }
        shooter.stopShooters();
        topIntake.stop();
        driveTrain.driveToFieldCentric(-30, 17, 0, power);
        driveTrain.driveToFieldCentric(-48, 89, -90, power);


    }
}
