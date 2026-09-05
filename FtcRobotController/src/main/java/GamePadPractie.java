package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class GamePadPractie extends OpMode {

    boolean weight;
    double powerRev = 1.0;
    double leftXWeight = 1.0;
    double leftYWeight = 1.0;

    @Override

    public void init() {

    }
    @Override
    public void loop() {

        double leftX = gamepad1.left_stick_x;
        double leftY = -gamepad1.left_stick_y;
        double trigLeft = gamepad1.left_trigger;
        double trigRight = gamepad1.right_trigger;

        telemetry.addData("leftX", leftX);
        telemetry.addData("leftY", leftY);
        telemetry.addData("a", gamepad1.a);
        telemetry.addData("b", gamepad1.b);
        telemetry.addData("left stick",gamepad1.left_stick_button);
        telemetry.addData("leftTrig", trigLeft);
        telemetry.addData("rightTrig", trigRight);
        telemetry.addData("DpadLeft", gamepad1.dpad_left);
        telemetry.addData("DpadDown", gamepad1.dpad_down);
        telemetry.addData("leftStickButton", gamepad1.left_stick_button);
     //   telemetry.addData("difference of x", leftX - X);
        telemetry.addData("sum of triggers", trigLeft + trigRight);

        if (gamepad1.left_stick_button) {
            weight = !weight;
        }
        if (weight) {
            powerRev = 1.0;
        } else if (!weight) {
            powerRev = 0.5;
        }
        leftXWeight = leftX * powerRev;
        leftYWeight = leftY * powerRev;
        telemetry.addData("wight",weight);
        telemetry.addData("left stick X weight",leftXWeight);
        telemetry.addData("left stick Y weight",leftYWeight);
    }
}
