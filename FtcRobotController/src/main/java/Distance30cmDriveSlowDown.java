package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDriveMotorSpeed;
import org.firstinspires.ftc.teamcode.mechanisms.SensorDistance;

//@Disabled
@TeleOp
public class Distance30cmDriveSlowDown extends OpMode {
    SensorDistance distance = new SensorDistance();
    ArcadeDriveMotorSpeed drive = new ArcadeDriveMotorSpeed();

    double tooClose = 30;
    double realClose = 10;
    double forward, strafe, rotate, maxSpeed;
    @Override
    public void init() {
        distance.init(hardwareMap);
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {


        double detectedDistance = distance.getDistance();

        telemetry.addData("distance", detectedDistance);
        if (detectedDistance <= tooClose) {
            telemetry.addData("too close!!","");
            maxSpeed = (detectedDistance-realClose)/(tooClose-realClose);
        } else if (detectedDistance < realClose){
            telemetry.addData("real close!!","");
            maxSpeed = 0;
        } else {
            maxSpeed = 1;
        }
        telemetry.addData("motor speed", (detectedDistance-realClose) /
                (tooClose - realClose));

        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        drive.driveRobotRelative(forward, strafe, rotate, maxSpeed);
    }
}
