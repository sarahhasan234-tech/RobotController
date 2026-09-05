package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.arcadeDrive;

@Disabled
@TeleOp
public class mechanimMotorPractice extends OpMode {
    arcadeDrive drive = new arcadeDrive();
    double Throttle, Spin, rightYinput;
    @Override
    public void init() {
        drive.init(hardwareMap);

    }

    @Override
    public void loop() {
        Throttle = -gamepad1.left_stick_y;
        Spin = gamepad1.left_stick_x;
        drive.drive(Throttle, Spin);
        rightYinput = gamepad1.right_stick_x;
        drive.strafe(rightYinput);
        telemetry.addData("rightX", gamepad1.right_stick_x);
    }
}
