package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Xbox Motor Control", group = "TeleOp")
public class XboxMotorControl extends LinearOpMode {

    private DcMotor Intake = null;
    private DcMotor Shooter = null;

    @Override
    public void runOpMode() {
        // Make sure these names ("motor2" and "motor3") match your Driver Hub configuration.
        DcMotor LeftBack = hardwareMap.get(DcMotor.class, "LeftBack");
        DcMotor RightBack = hardwareMap.get(DcMotor.class, "RightBack");

        telemetry.addData("Status", "Initialized. Waiting for Start.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // Read joystick values from Gamepad 1 (Xbox Controller)
            // Negate the stick value so pushing forward gives positive power
            double powerTwo = -gamepad1.left_stick_y;
            double powerThree = -gamepad1.right_stick_y; // wait, let's use right_stick_y

            // Apply power to the motors
            LeftBack.setPower(powerTwo);
            RightBack.setPower(powerTwo);
            System.out.println("Joystick raw value: " + gamepad1.left_stick_y);
            System.out.println("Processed power value: " + powerTwo);
            // Send telemetry data to the Driver Hub screen
            telemetry.addData("LeftBack", powerTwo);
            telemetry.addData("RightBack", powerTwo);
            telemetry.update();
        }
    }
}