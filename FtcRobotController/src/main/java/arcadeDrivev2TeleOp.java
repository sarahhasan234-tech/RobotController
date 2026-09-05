package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrivev3;
import org.firstinspires.ftc.teamcode.mechanisms.arcadeDrive;
import org.firstinspires.ftc.teamcode.mechanisms.arcadeDrivev2;

//@Disabled
@TeleOp
public class arcadeDrivev2TeleOp extends OpMode {
    //arcadeDrivev2 drive = new arcadeDrivev2();
    ArcadeDrivev3 drive = new ArcadeDrivev3();
    double throttle, spin, rotate;
    @Override
    public void init() {
        drive.init(hardwareMap);

    }

    @Override
    public void loop() {
        throttle = -gamepad1.left_stick_y;
        spin = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;


        drive.drive(throttle, spin, rotate);
        telemetry.addData("wheel rev", drive.getTicksPerRev());
       // rightYinput = gamepad1.right_stick_x;
      //  drive.strafe(rightYinput);
      //  telemetry.addData("rightX", gamepad1.right_stick_x);
    }
}
