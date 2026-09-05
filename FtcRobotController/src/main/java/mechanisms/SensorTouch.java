package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class SensorTouch {
    private DigitalChannel touchSensor;

    public void init(HardwareMap hwMap) {
        touchSensor = hwMap.get(DigitalChannel.class, "touch_sensor");
        touchSensor.setMode(DigitalChannel.Mode.INPUT);
    }

    public boolean TouchSensorState() {
        //default unpressed is true so not intuitive. Most people reverse it.
        return !touchSensor.getState();
    }

    public boolean isTouchSensorPressed() {

        return !touchSensor.getState();
    }
}
