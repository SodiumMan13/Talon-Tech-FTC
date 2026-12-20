package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Xbox Motor Control", group = "Drive")
public class XboxMotorControl extends LinearOpMode {
    private static final double TRIGGER_THRESHOLD = 0.05;
    private static final double SHOOTER_POWER = 1.0;
    private static final double INTAKE_POWER = 0.8;

    private DcMotor LeftBack;
    private DcMotor RightBack;
    private DcMotor Shooter;
    private DcMotor Intake;

    @Override
    public void runOpMode() {
        LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        RightBack = hardwareMap.get(DcMotor.class, "RightBack");
        Shooter = hardwareMap.get(DcMotor.class, "Shooter");
        Intake = hardwareMap.get(DcMotor.class, "Intake");

        // Reverse right-side motors if mounted opposite to left-side motors
        RightBack.setDirection(DcMotor.Direction.REVERSE);

        LeftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // Forward/backward is inverted on FTC gamepads (-left_stick_y = forward)
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.left_stick_x;


            double leftBackPower = drive + turn;
            double rightBackPower = drive - turn;

            double maxPower = Math.max(Math.abs(leftBackPower), Math.abs(rightBackPower));
            if (maxPower > 1.0) {
                leftBackPower /= maxPower;
                rightBackPower /= maxPower;
            }

            LeftBack.setPower(leftBackPower);
            RightBack.setPower(rightBackPower);

            if (gamepad1.right_bumper) {
                shootBall();
            if (gamepad1.left_bumper) {
                inTake();
            }
            }
        }
    }
    private boolean shooter_on = false;
    private boolean intake_on = false;
    public void shootBall() {
        if (!shooter_on) {
            shooter_on = true;
            Shooter.setPower(1);
        }
        else if (shooter_on) {
            shooter_on = false;
            Shooter.setPower(0);
        }
    }
    public void inTake() {
        if (!intake_on) {
            intake_on = true;
            Intake.setPower(1);
        }
        else if (intake_on) {
            intake_on = false;
            Intake.setPower(0);
        }
    }
}
