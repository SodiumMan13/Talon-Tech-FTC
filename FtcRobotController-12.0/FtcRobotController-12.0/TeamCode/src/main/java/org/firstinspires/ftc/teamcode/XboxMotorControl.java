package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Xbox Motor Control", group = "Drive")
public class XboxMotorControl extends LinearOpMode {
    private static final double TRIGGER_THRESHOLD = 0.05;
    private static final double SHOOTER_POWER = 1.0;
    private static final double INTAKE_POWER = 0.8;

    private DcMotor LeftFront;
    private DcMotor RightFront;
    private DcMotor LeftBack;
    private DcMotor RightBack;
    private DcMotor Shooter;
    private DcMotor Intake;

    @Override
    public void runOpMode() {
        // Expansion Hub motors
        LeftFront = hardwareMap.get(DcMotor.class, "LeftFront");
        RightFront = hardwareMap.get(DcMotor.class, "RightFront");

        // Control Hub motors
        LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        RightBack = hardwareMap.get(DcMotor.class, "RightBack");
        Shooter = hardwareMap.get(DcMotor.class, "Shooter");
        Intake = hardwareMap.get(DcMotor.class, "Intake");

        // Reverse right-side motors if mounted opposite to left-side motors
        RightFront.setDirection(DcMotor.Direction.REVERSE);
        RightBack.setDirection(DcMotor.Direction.REVERSE);

        LeftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LeftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double drive = -gamepad1.left_stick_y;
            double turn = gamepad1.right_stick_x;

            double leftPower = drive + turn;
            double rightPower = drive - turn;

            double maxPower = Math.max(Math.abs(leftPower), Math.abs(rightPower));
            if (maxPower > 1.0) {
                leftPower /= maxPower;
                rightPower /= maxPower;
            }

            LeftFront.setPower(leftPower);
            LeftBack.setPower(leftPower);
            RightFront.setPower(rightPower);
            RightBack.setPower(rightPower);

            // RT shoots the ball
            double shooterPower = gamepad1.right_trigger > TRIGGER_THRESHOLD
                    ? gamepad1.right_trigger * SHOOTER_POWER
                    : 0.0;
            Shooter.setPower(shooterPower);

            // LT turns on the intake
            double intakePower = gamepad1.left_trigger > TRIGGER_THRESHOLD
                    ? gamepad1.left_trigger * INTAKE_POWER
                    : 0.0;
            Intake.setPower(intakePower);

            telemetry.addData("Drive / Turn", "%.2f / %.2f", drive, turn);
            telemetry.addData("Left / Right", "%.2f / %.2f", leftPower, rightPower);
            telemetry.addData("Shooter (RT) / Intake (LT)", "%.2f / %.2f", shooterPower, intakePower);
            telemetry.update();
        }
    }
}