package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDrive {
    private DcMotor frontLMotor, backLMotor, frontRMotor, backRMotor;
    private IMU imu;
    public void init(HardwareMap hwmap) {
        frontLMotor = hwmap.get(DcMotor.class, "frontleft");
        frontRMotor = hwmap.get(DcMotor.class, "frontright");
        backLMotor = hwmap.get(DcMotor.class, "rearleft");
        backRMotor = hwmap.get(DcMotor.class, "rearright");

        frontLMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hwmap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot
                (RevHubOrientationOnRobot.LogoFacingDirection.UP,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        imu.initialize(new IMU.Parameters(RevOrientation));
     //   telemetry.addData("heading", imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));

    }
    public void drive(double forward, double strafe, double rotate) {
        double frontLPower = forward + strafe + rotate;
        double backLPower = forward -strafe +rotate;
        double frontRPower = forward -strafe - rotate;
        double backRPower = forward + strafe - rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;

        maxPower = Math.max(maxPower, Math.abs(frontLPower));
        maxPower = Math.max(maxPower, Math.abs(backLPower));
        maxPower = Math.max(maxPower, Math.abs(frontRPower));
        maxPower = Math.max(maxPower, Math.abs(backRPower));

        frontLMotor.setPower(maxSpeed * (frontLPower/maxPower));
        backLMotor.setPower(maxSpeed*(backLPower/maxPower));
        frontRMotor.setPower(maxSpeed*(frontRPower/maxPower));
        backRMotor.setPower(maxSpeed*(backRPower/maxPower));

    }
    public void driveFieldRelative(double forward, double strafe, double rotate) {
        double theta = Math.atan2(forward, strafe);
        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));
        double newForward = r*Math.sin(theta);
        double newStrafe = r*Math.cos(theta);
        this.drive(newForward, newStrafe, rotate);
    }
}
