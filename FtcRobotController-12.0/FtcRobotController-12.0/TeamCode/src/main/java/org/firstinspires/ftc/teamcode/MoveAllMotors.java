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
    private DcMotor LeftFront = null;
    private DcMotor RightFront = null;

    @Override
    public void runOpMode() {
        Intake  = hardwareMap.get(DcMotor.class, "Intake");
        RightBack = hardwareMap.get(DcMotor.class, "RightBack");
        LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        Shooter  = hardwareMap.get(DcMotor.class, "Shooter");
        LeftFront = hardwareMap.get(DcMotor.class, "LeftFront");
        RightFront = hardwareMap.get(DcMotor.class, "RightFront");

        telemetry.addData("Status", "Initialized. Press Play to move immediately!");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            Intake.setPower(1);
            //Positive is correct direction for intake and shooter
            RightBack.setPower(0);
            LeftBack.setPower(0);
            Shooter.setPower(0);
            LeftFront.setPower(.3);
            RightFront.setPower(.3);
            telemetry.addData("Status", "Motors are running!");
            telemetry.update();
        }

        Intake.setPower(0);
        RightBack.setPower(0);
        LeftBack.setPower(0);
        Shooter.setPower(0);
        LeftFront.setPower(0);
    }
}