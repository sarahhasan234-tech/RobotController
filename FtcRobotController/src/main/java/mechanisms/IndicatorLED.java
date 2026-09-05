package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.LED;

public class IndicatorLED {
    private LED redLed;
    private LED greenLed;

    public void init(HardwareMap hwMap) {
        redLed = hwMap.get(LED.class, "led_green");
        greenLed = hwMap.get(LED.class, "led_red");
    }

    /* will replace this setter with 2 variables to just 1 variable.
    public void setRedLed(boolean isOn) {
        if (isOn) {
            redLed.on();
        } else {
            redLed.off();
        }
    }

    public void setGreenLed(boolean isOn) {
        if (isOn) {
            greenLed.on();
        } else {
            greenLed.off();
        }
    }
     */
    //New setter with 1 variable to call
    public void setColor (String color) {
        if (color.equals("green")) {
            greenLed.on();
            redLed.off();
        } else if (color.equals("red")) {
            greenLed.off();
            redLed.on();
        } else if (color.equals("orange")) {
            greenLed.on();
            redLed.off();
        } else {
            greenLed.off();
            redLed.off();
        }
    }

}
