package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "Xbox Motor Control", group = "Drive")
public class XboxMotorControl extends LinearOpMode {

    private DcMotor Shooter;
    private DcMotor Intake;

    private boolean shooter_on = false;
    private boolean intake_on = false;

    private boolean lastRightStickY = false;
    private boolean lastRightStickX = false;

    @Override
    public void runOpMode() {
        DcMotor leftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        DcMotor rightBack = hardwareMap.get(DcMotor.class, "RightBack");
        Shooter = hardwareMap.get(DcMotor.class, "Shooter");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        DcMotor leftFront = hardwareMap.get(DcMotor.class, "LeftFront");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "RightFront");

        // Reverse right-side motors if mounted opposite to left-side motors
        rightBack.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.FORWARD);

        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // Forward/backward is inverted on FTC gamepads (-left_stick_y = forward)
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.left_stick_x;


            double leftPower = drive + turn;
            double rightPower = drive - turn;

            double maxPower = Math.max(Math.abs(leftPower), Math.abs(rightPower));
            if (maxPower > 1.0) {
                leftPower /= maxPower;
                rightPower /= maxPower;
            }

            leftBack.setPower(leftPower);
            leftFront.setPower(leftPower);
            rightBack.setPower(rightPower);
            rightFront.setPower(rightPower);

            // Single press / rising-edge detection for shooter
            boolean currentRightStickY = gamepad1.right_stick_y > 0.5;
            if (currentRightStickY && !lastRightStickY) {
                shootBall();
            }
            lastRightStickY = currentRightStickY;

            // Single press / rising-edge detection for intake
            boolean currentRightStickX = gamepad1.right_stick_x > 0.5;
            if (currentRightStickX && !lastRightStickX) {
                inTake();
            }
            lastRightStickX = currentRightStickX;
            }
        }

    public void shootBall() {
        if (!shooter_on) {
            shooter_on = true;
            Shooter.setPower(0.8);
        }
        else {
            shooter_on = false;
            Shooter.setPower(0);
        }
    }

    public void inTake() {
        if (!intake_on) {
            intake_on = true;
            Intake.setPower(1);
        }
        else {
            intake_on = false;
            Intake.setPower(0);
        }
    }
}