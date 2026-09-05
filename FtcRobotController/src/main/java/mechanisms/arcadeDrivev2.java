package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class arcadeDrivev2 {
    private DcMotor FrontLeft, FrontRight, BackLeft, BackRight;
    public void init(HardwareMap hwMap) {
        FrontLeft = hwMap.get(DcMotor.class, "frontleft");
        FrontRight = hwMap.get(DcMotor.class, "frontright");
        BackLeft = hwMap.get(DcMotor.class, "rearleft");
        BackRight = hwMap.get(DcMotor.class, "rearright");

        FrontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FrontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        BackLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        BackRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        FrontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        BackLeft.setDirection(DcMotorSimple.Direction.REVERSE);

        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void drive(double throttle, double spin, double rotate) {
        double denominator = Math.max(Math.abs(spin) + Math.abs(throttle) +
                Math.abs(rotate), 1);

        double frontLPower = (throttle + spin + rotate) / denominator;
        double backLPower = (throttle - spin + rotate) / denominator;
        double frontRPower = (throttle - spin - rotate) / denominator;
        double backRPower = (throttle + spin - rotate) / denominator;

       /*
        double rightPower = Throttle - Spin;
        double largest = Math.max(Math.abs(leftPower), Math.abs(rightPower));
        if (largest > 1.0) {
            leftPower /= largest;
            rightPower /= largest;
        }
        */

        FrontLeft.setPower(frontLPower);
        FrontRight.setPower(backLPower);
        BackLeft.setPower(frontRPower);
        BackRight.setPower(backRPower);
    }
    /*
    public void strafe(double rightYInput) {
        FrontLeft.setPower(rightYInput);
        FrontRight.setPower(rightYInput);
        BackLeft.setPower(rightYInput);
        BackRight.setPower(rightYInput);

    }
     */
}
