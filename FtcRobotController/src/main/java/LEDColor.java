package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.IndicatorLED;

//@Disabled
@TeleOp
public class LEDColor extends OpMode {
    IndicatorLED led = new IndicatorLED();
    @Override
    public void init() {
        led.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.a) {
            led.setColor("green");
        } else if (gamepad1.b){
            led.setColor("red");
        } else if (gamepad1.y) {
            led.setColor("orange");
        } else {
            led.setColor("");
        }
    }
}
