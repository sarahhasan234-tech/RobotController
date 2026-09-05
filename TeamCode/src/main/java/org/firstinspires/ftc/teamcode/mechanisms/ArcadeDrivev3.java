package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;


//Buld code is from Pratt's MecanumDrive code
//and take out the imu portion since it's not needed from ArcadeDrive
public class ArcadeDrivev3 {
    private DcMotor frontLMotor, backLMotor, frontRMotor, backRMotor;
    private double ticksPerRev;

  //  private IMU imu;
    public void init(HardwareMap hwmap) {
     /*   frontLMotor = hwmap.get(DcMotor.class, "frontleft");
        frontRMotor = hwmap.get(DcMotor.class, "frontright");
        backLMotor = hwmap.get(DcMotor.class, "rearleft");
        backRMotor = hwmap.get(DcMotor.class, "rearright");
      */
        frontLMotor = hwmap.get(DcMotor.class, "leftfront");
        frontRMotor = hwmap.get(DcMotor.class, "rightfront");
        backLMotor = hwmap.get(DcMotor.class, "leftback");
        backRMotor = hwmap.get(DcMotor.class, "rightback");
        frontLMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backLMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        frontLMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        //backRMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        //add this line to find ticks per revolution
        ticksPerRev = frontLMotor.getMotorType().getTicksPerRev();
     //   ticksPerRev = motor.getMotorType().getTicksPerRev();

    /*    imu = hwmap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot
                (RevHubOrientationOnRobot.LogoFacingDirection.UP,
                        RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        imu.initialize(new IMU.Parameters(RevOrientation));
    */

    }
    public void drive(double forward, double strafe, double rotate) {
        double frontLPower = forward + strafe + rotate;
        double backLPower = forward -strafe +rotate;
        double frontRPower = forward -strafe - rotate;
        double backRPower = forward + strafe - rotate;

        double maxPower = 1.0;
        double maxSpeed = .25;

        maxPower = Math.max(maxPower, Math.abs(frontLPower));
        maxPower = Math.max(maxPower, Math.abs(backLPower));
        maxPower = Math.max(maxPower, Math.abs(frontRPower));
        maxPower = Math.max(maxPower, Math.abs(backRPower));

        frontLMotor.setPower(maxSpeed * (frontLPower/maxPower));
        backLMotor.setPower(maxSpeed*(backLPower/maxPower));
        frontRMotor.setPower(maxSpeed*(frontRPower/maxPower));
        backRMotor.setPower(maxSpeed*(backRPower/maxPower));

    }
    /* Replace Freld Relative drive to Robot relative drive mode
    public void driveFieldRelative(double forward, double strafe, double rotate) {
        double theta = Math.atan2(forward, strafe);
        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));
        double newForward = r*Math.sin(theta);
        double newStrafe = r*Math.cos(theta);
        this.drive(newForward, newStrafe, rotate);
    }
    */

    public void driveRobotRelative(double forward, double strafe, double rotate) {
        this.drive(forward, strafe, rotate);
    }

    //add this to find revolutions
    public double getTicksPerRev() {
        return frontLMotor.getCurrentPosition() / ticksPerRev;
    }
}
