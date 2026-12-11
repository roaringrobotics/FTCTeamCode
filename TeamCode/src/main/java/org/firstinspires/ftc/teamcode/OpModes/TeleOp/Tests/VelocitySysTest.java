package org.firstinspires.ftc.teamcode.OpModes.TeleOp.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.RobotHardware.Intake;
import org.firstinspires.ftc.teamcode.RobotHardware.VelocityTestHardware;

public class VelocitySysTest extends OpMode {

    private VelocityTestHardware shooter;
    private Intake bottomIntake;
    private Intake topIntake;
    private static final double SHOOT_SPEED = 1300;

    @Override
    public void init() {
        shooter = new VelocityTestHardware(hardwareMap);
        Intake bottomIntake = new Intake(hardwareMap, "right bottom", "left bottom");
        Intake topIntake = new Intake(hardwareMap, "right top", "left top");

        telemetry.addLine("Velocity Shooter Test Ready");
        telemetry.addLine("RT = Spin up shooter");
        telemetry.addLine("A = Feed ball (only fires when ready)");
        telemetry.update();
    }

    @Override
    public void loop() {


        if (gamepad1.right_bumper) {
            shooter.setTargetVelocity(SHOOT_SPEED);
        } else {
            shooter.stop();
            shooter.stopFeed();
        }


        if (gamepad1.a && shooter.isReady()) {
            shooter.feed();
        } else {
            shooter.stopFeed();
        }
        if (gamepad1.right_trigger > 0.5) {
            topIntake.intake();
        } else {
            topIntake.stop();
        }
        if (gamepad1.left_trigger > 0.5){
            topIntake.outtake();
        }


        telemetry.addData("Target Velocity", SHOOT_SPEED);
        telemetry.addData("Current Velocity", shooter.getVelocity());
        telemetry.addData("Ready To Fire", shooter.isReady());
        telemetry.update();
    }
}
