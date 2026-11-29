package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "MoveAllMotors", group = "Test")
public class MoveAllMotors extends LinearOpMode {

    private DcMotor Shooter = null;
    private DcMotor RightBack = null;
    private DcMotor LeftBack = null;
    private DcMotor Intake = null;

    @Override
    public void runOpMode() {
        // 1. Link hardware names to your robot configuration
        Intake  = hardwareMap.get(DcMotor.class, "Intake");
        RightBack = hardwareMap.get(DcMotor.class, "RightBack");
        LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        Shooter  = hardwareMap.get(DcMotor.class, "Shooter");

        telemetry.addData("Status", "Initialized. Press Play to move immediately!");
        telemetry.update();

        // 2. Wait for driver to press INIT, but skip waiting for PLAY or joystick input
        waitForStart();

        // 3. This runs the exact second you press Play on the Driver Station
        while (opModeIsActive()) {
            Intake.setPower(0);
            //Positive is correct direction for intake and shooter
            RightBack.setPower(1);
            LeftBack.setPower(1);
            Shooter.setPower(0);

            telemetry.addData("Status", "Motors are running at 60% power!");
            telemetry.update();
        }

        // Stop motors when OpMode ends
        Intake.setPower(0);
        RightBack.setPower(0);
        LeftBack.setPower(0);
        Shooter.setPower(0);
    }
}