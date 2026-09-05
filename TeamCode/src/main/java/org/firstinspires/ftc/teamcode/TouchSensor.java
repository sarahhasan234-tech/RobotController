package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.SensorTouch;
@Disabled
@TeleOp
public class TouchSensor extends OpMode {

    SensorTouch touch = new SensorTouch();

    String touchSensorStatus;

    @Override
    public void init() {
        touch.init(hardwareMap);
    }

    @Override
    public void loop() {
    //    String touchSensorStatus;

        if (touch.isTouchSensorPressed()) {
            touchSensorStatus = "pressed";
        } else {
            touchSensorStatus = "not pressed";
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor state", touchSensorStatus);

    }
}
