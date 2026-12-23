package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Mecanum Encoder Auto")
public class AutonomousMode extends LinearOpMode {
    private DcMotor LeftBack;
    private DcMotor RightBack;
    private DcMotor LeftFront;
    private DcMotor RightFront;

    private static final double TICKS_PER_REV = 537.7;
    private static final double WHEEL_DIAMETER_IN = 3.78;
    private static final double TICKS_PER_INCH = TICKS_PER_REV / (Math.PI * WHEEL_DIAMETER_IN);

    private static final double STRAFE_MULTIPLIER = 1.10;
    private static final double INCHES_PER_DEGREE = 0.14;

    @Override
    public void runOpMode() {
        LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        RightBack = hardwareMap.get(DcMotor.class, "RightBack");
        LeftFront = hardwareMap.get(DcMotor.class, "LeftFront");
        RightFront = hardwareMap.get(DcMotor.class, "RightFront");

        RightBack.setDirection(DcMotorSimple.Direction.REVERSE);
        LeftBack.setDirection(DcMotorSimple.Direction.REVERSE);

        setAllModes(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        setAllModes(DcMotor.RunMode.RUN_USING_ENCODER);

        LeftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LeftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized - Ready");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            driveStraight(0.5, 24.0, 4.0);
            strafe(0.5, 18.0, 4.0);
            turnDegrees(0.4, 90.0, 3.0);
            driveStraight(0.5, -12.0, 3.0);
        }
    }

    public void driveStraight(double speed, double inches, double timeoutSec) {
        int ticks = (int) Math.round(inches * TICKS_PER_INCH);
        moveByTicks(speed, ticks, ticks, ticks, ticks, timeoutSec);
    }

    public void strafe(double speed, double rightInches, double timeoutSec) {
        int ticks = (int) Math.round(rightInches * TICKS_PER_INCH * STRAFE_MULTIPLIER);
        moveByTicks(speed, -ticks, ticks, ticks, -ticks, timeoutSec);
    }

    public void turnDegrees(double speed, double clockwiseDegrees, double timeoutSec) {
        int ticks = (int) Math.round(clockwiseDegrees * INCHES_PER_DEGREE * TICKS_PER_INCH);
        moveByTicks(speed, ticks, -ticks, ticks, -ticks, timeoutSec);
    }

    private void moveByTicks(double speed, int flTicks, int frTicks, int blTicks, int brTicks, double timeoutSec) {
        if (!opModeIsActive()) return;

        int flTarget = LeftFront.getCurrentPosition() + flTicks;
        int frTarget = LeftFront.getCurrentPosition() + frTicks;
        int blTarget = LeftFront.getCurrentPosition() + blTicks;
        int brTarget = LeftFront.getCurrentPosition() + brTicks;

        setAllModes(DcMotor.RunMode.RUN_TO_POSITION);

        ElapsedTime timer = new ElapsedTime();
        setAllPower(Math.abs(speed));

        while (opModeIsActive()
                && timer.seconds() < timeoutSec
                && LeftFront.isBusy()
                && RightFront.isBusy()
                && LeftBack.isBusy()
                && RightBack.isBusy()) {
            telemetry.addData("FL / FR", "%d / %d", LeftFront.getCurrentPosition(), RightFront.getCurrentPosition());
            telemetry.addData("BL / BR", "%d / %d", LeftBack.getCurrentPosition(), RightBack.getCurrentPosition());
            telemetry.update();
        }

        setAllPower(0);
        setAllModes(DcMotor.RunMode.RUN_USING_ENCODER);
        
    }

    private void setAllModes(DcMotor.RunMode mode) {
        LeftFront.setMode(mode);
        RightFront.setMode(mode);
        LeftBack.setMode(mode);
        RightBack.setMode(mode);
    }

    private void setAllPower(double power) {
        LeftFront.setPower(power);
        RightFront.setPower(power);
        LeftBack.setPower(power);
        RightBack.setPower(power);
    }

}
