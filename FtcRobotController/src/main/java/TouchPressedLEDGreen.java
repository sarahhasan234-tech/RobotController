package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.IndicatorLED;
import org.firstinspires.ftc.teamcode.mechanisms.SensorTouch;

@Disabled
@TeleOp
public class TouchPressedLEDGreen extends OpMode {

    SensorTouch touch = new SensorTouch();
    IndicatorLED led = new IndicatorLED();
    String touchSensorStatus;

    @Override
    public void init() {
        touch.init(hardwareMap);
        led.init(hardwareMap);
    }

    @Override
    public void loop() {
    //    String touchSensorStatus;

        if (touch.isTouchSensorPressed()) {
            touchSensorStatus = "pressed";
            led.setColor("green");
        } else {
            touchSensorStatus = "not pressed";
            led.setColor("red");
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor state", touchSensorStatus);

    }
}
