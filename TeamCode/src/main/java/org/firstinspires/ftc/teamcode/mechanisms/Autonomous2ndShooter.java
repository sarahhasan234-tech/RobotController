package org.firstinspires.ftc.teamcode.mechanisms;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Autonomous(name = "Autonomous2ndShooter")
public class Autonomous2ndShooter extends OpMode {

    final double WAIT_TIME  = 15.0;

    final double DRIVE_SPEED = 0.5;
    final double WHEEL_DIAMETER_MM = 96;
    final double ENCODER_TICKS_PER_REV = 537.7;
    final double TICKS_PER_MM = (ENCODER_TICKS_PER_REV / (WHEEL_DIAMETER_MM * Math.PI));


    private final ElapsedTime driveTimer = new ElapsedTime();
    private final ElapsedTime autoTimer = new ElapsedTime();

    private DcMotor leftFrontDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightBackDrive = null;


    private enum AutonomousState
    {
        WAIT,
        DRIVE_FORWARD,
        COMPLETE
    }

    private AutonomousState autonomousState;

    @Override
    public void init()
    {
        autonomousState = AutonomousState.WAIT;

        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class,"right_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class,"left_back_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");

        leftFrontDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotorSimple.Direction.REVERSE);

        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontDrive.setZeroPowerBehavior(BRAKE);
        rightFrontDrive.setZeroPowerBehavior(BRAKE);
        leftBackDrive.setZeroPowerBehavior(BRAKE);
        rightBackDrive.setZeroPowerBehavior(BRAKE);


    }

    @Override
    public void start()
    {
        autoTimer.reset();
        driveTimer.reset();
    }

    @Override
    public void loop()
    {
        switch (autonomousState){
            case WAIT:
                if(autoTimer.seconds() >= WAIT_TIME )
                {
                    driveTimer.reset();
                    autonomousState = AutonomousState.DRIVE_FORWARD;
                }
                break;

            case DRIVE_FORWARD:
                if(drive(DRIVE_SPEED, 600, DistanceUnit.MM,0.5)){
                    autonomousState = AutonomousState.COMPLETE;
                }
                break;

            case COMPLETE:
                leftFrontDrive.setPower(0);
                rightFrontDrive.setPower(0);
                leftBackDrive.setPower(0);
                rightBackDrive.setPower(0);
                telemetry.addLine("Auto Complete !");
                break;
        }

    }

    boolean drive(double speed, double distance, DistanceUnit distanceUnit, double holdSeconds){
        final double TOLERANCE_MM = 10;

        double targetPosition = (distanceUnit.toMm(distance) * TICKS_PER_MM);

        leftFrontDrive.setTargetPosition((int) targetPosition);
        rightFrontDrive.setTargetPosition((int) targetPosition);
        leftBackDrive.setTargetPosition((int) targetPosition);
        rightBackDrive.setTargetPosition((int) targetPosition);

        leftFrontDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        leftFrontDrive.setPower(speed);
        rightFrontDrive.setPower(speed);
        leftBackDrive.setPower(speed);
        rightBackDrive.setPower(speed);

        boolean allMotorsAtTarget =
                Math.abs(targetPosition - leftFrontDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM) &&
                        Math.abs(targetPosition - rightFrontDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM) &&
                        Math.abs(targetPosition - leftBackDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM) &&
                        Math.abs(targetPosition - rightBackDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM);

        if(!allMotorsAtTarget){
            driveTimer.reset();
        }
        return allMotorsAtTarget && driveTimer.seconds() > holdSeconds;

    }


}
