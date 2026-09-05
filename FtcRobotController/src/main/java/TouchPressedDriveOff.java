package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrivev3;
import org.firstinspires.ftc.teamcode.mechanisms.IndicatorLED;
import org.firstinspires.ftc.teamcode.mechanisms.SensorTouch;

@Disabled
@TeleOp
public class TouchPressedDriveOff extends OpMode {

    SensorTouch touch = new SensorTouch();
//    IndicatorLED led = new IndicatorLED();
    ArcadeDrivev3 drive = new ArcadeDrivev3();

    String touchSensorStatus;
    double forward, strafe, rotate;

    @Override
    public void init() {
        touch.init(hardwareMap);
    //    led.init(hardwareMap);
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {
    //    String touchSensorStatus;
    //    double forward, strafe, rotate;

        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (touch.isTouchSensorPressed()) {
            touchSensorStatus = "pressed";
         //   led.setColor("green");
            drive.driveRobotRelative(0, 0, 0);
        } else {
            touchSensorStatus = "not pressed";
        //    led.setColor("red");
            drive.driveRobotRelative(forward, strafe, rotate);
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor state", touchSensorStatus);

    }
}
