package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class TouchPressedDriveBack extends OpMode {

    SensorTouch touch = new SensorTouch();
    //    IndicatorLED led = new IndicatorLED();
    ArcadeDrivev3 drive = new ArcadeDrivev3();

    String touchSensorStatus;
    double forward, strafe, rotate;

    @Override
    public void init() {
        touch.init(hardwareMap);
    //        led.init(hardwareMap);
        drive.init(hardwareMap);
     //  drive.setMotorZeroType(frontLMotor.ZeroPowerBehavior.BRAKE);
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
        //    led.setColor("green");
/*
            //Add this section to make robot move back when touch sensor is pressed
            //Option 1: Use a timer
            //set a timer in ms
            //and then move back for .5 sec
            long startTime = System.currentTimeMillis();
            while ((System.currentTimeMillis() < startTime) < 500 ) {
                drive.driveRobotRelative(-1,0,0)
            }
         //   while (System.currentTimeMillis() - startTime) < 500) {
           //     drive.driveRobotRelative(-1, 0, 0);
           // }


 */

            //Option2: move back several revolutions
            while (drive.getTicksPerRev()<=-3) {
                telemetry.addData("wheel rev", drive.getTicksPerRev());
                drive.driveRobotRelative(-1,0,0);
            }



        } else {
            touchSensorStatus = "not pressed";
        //    led.setColor("red");
            drive.driveRobotRelative(forward, strafe, rotate);
        }
        telemetry.addData("touch sensor state", touch.TouchSensorState());
        telemetry.addData("touch sensor state", touchSensorStatus);
        telemetry.addData("wheel rev", drive.getTicksPerRev());
    }
}
