package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

/*
   Left stick            drive and strafe
   Left / right trigger  turn left / right
   Right bumper          shooter on/off
   Left bumper           intake on/off
   B (hold)              reverse intake to clear a jam
 */
@TeleOp(name = "Xbox Motor Control", group = "Drive")
public class XboxMotorControl extends LinearOpMode {

    // Tuning values
    private static final double SHOOTER_POWER = -0.8;
    private static final double INTAKE_POWER = 1.0;
    private static final double STRAFE_CORRECTION = 1.1;

    private DcMotor leftFront, rightFront, leftBack, rightBack;
    private DcMotor shooter, intake;

    private boolean shooterOn = false;
    private boolean intakeOn = false;

    @Override
    public void runOpMode() {
        initHardware();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        gamepad1.rightBumperWasPressed();
        gamepad1.leftBumperWasPressed();

        while (opModeIsActive()) {
            drive();
            controlShooter();
            controlIntake();

            telemetry.addData("Shooter", shooterOn ? "ON" : "off");
            telemetry.addData("Intake", gamepad1.b ? "REVERSE" : (intakeOn ? "ON" : "off"));
            telemetry.update();
        }
    }

    private void initHardware() {
        leftFront = hardwareMap.get(DcMotor.class, "LeftFront");
        rightFront = hardwareMap.get(DcMotor.class, "RightFront");
        leftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        rightBack = hardwareMap.get(DcMotor.class, "RightBack");
        shooter = hardwareMap.get(DcMotor.class, "Shooter");
        intake = hardwareMap.get(DcMotor.class, "Intake");

        leftFront.setDirection(DcMotor.Direction.FORWARD);
        leftBack.setDirection(DcMotor.Direction.FORWARD);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);

        for (DcMotor motor : new DcMotor[] {leftFront, rightFront, leftBack, rightBack, intake}) {
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    private void drive() {
        double forward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x * STRAFE_CORRECTION;
        double turn = gamepad1.right_trigger - gamepad1.left_trigger;


        double scale = Math.max(1.0, Math.abs(forward) + Math.abs(strafe) + Math.abs(turn));

        leftFront.setPower((forward + strafe + turn) / scale);
        rightFront.setPower((forward - strafe - turn) / scale);
        leftBack.setPower((forward - strafe + turn) / scale);
        rightBack.setPower((forward + strafe - turn) / scale);
    }

    private void controlShooter() {
        if (gamepad1.rightBumperWasPressed()) {
            shooterOn = !shooterOn;
        }
        shooter.setPower(shooterOn ? SHOOTER_POWER : 0);
    }

    private void controlIntake() {
        if (gamepad1.leftBumperWasPressed()) {
            intakeOn = !intakeOn;
        }

        if (gamepad1.b) {
            intake.setPower(-INTAKE_POWER);
        } else {
            intake.setPower(intakeOn ? INTAKE_POWER : 0);
        }
    }
}