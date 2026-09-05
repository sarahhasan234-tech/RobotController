package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.SensorTouch2;
@Disabled
@TeleOp
public class TouchPressed extends OpMode {

    SensorTouch2 touch = new SensorTouch2();
    String touchSensorStatus;

    public void init() {
        touch.init(hardwareMap);
    }

    @Override
    public void loop() {

        if (touch.isTouchSensorPressed()) {
            touchSensorStatus = "pressed";
        } else {
            touchSensorStatus = "not pressed";
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor",touchSensorStatus);
    }
}
