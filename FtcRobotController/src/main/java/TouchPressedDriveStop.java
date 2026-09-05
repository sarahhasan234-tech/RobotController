package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrivev3;
import org.firstinspires.ftc.teamcode.mechanisms.SensorTouch2;

@Disabled
@TeleOp
public class TouchPressedDriveStop extends OpMode {

    SensorTouch2 touch = new SensorTouch2();
    ArcadeDrivev3 drive = new ArcadeDrivev3();

    String touchSensorStatus;
    double forward, strafe, rotate;

    public void init() {
        touch.init(hardwareMap);
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (touch.isTouchSensorPressed()) {
            touchSensorStatus = "pressed";
            drive.driveRobotRelative(0,0,0);
        } else {
            touchSensorStatus = "not pressed";
            drive.driveRobotRelative(forward, strafe, rotate);
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor",touchSensorStatus);
    }
}
