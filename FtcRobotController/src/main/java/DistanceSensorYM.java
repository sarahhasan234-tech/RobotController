package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.SensorDistance;

//@Disabled
@TeleOp
public class DistanceSensorYM extends OpMode {
    SensorDistance distance = new SensorDistance();

    @Override
    public void init() {
        distance.init(hardwareMap);
    }

    @Override
    public void loop() {
        double dist = distance.getDistance();
        telemetry.addData("Distance", distance.getDistance());

        if (dist > 20) {
            telemetry.addData("Distance", "Far");
        } else if (dist >= 10) {
            telemetry.addData("Distance", "Medium");
        } else {
            telemetry.addData("Distance", "Real Close");
        }
    }
}
