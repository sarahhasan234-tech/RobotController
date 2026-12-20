package org.firstinspires.ftc.teamcode.mechanisms;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


@Autonomous
public abstract class AutonomousNew extends OpMode {

    protected boolean isBlue = false;
    double side = 1;

    double launcherPowerPercentage  = 50.0;
    final double SPIN_UP_SECONDS = 2.0;
    final double SHOOT_SECONDS = 5.0;

    final double DRIVE_SPEED = 0.5;
    final double WHEEL_DIAMETER_MM = 96;
    final double ENCODER_TICKS_PER_REV = 537.7;
    final double TICKS_PER_MM = (ENCODER_TICKS_PER_REV / (WHEEL_DIAMETER_MM * Math.PI));

    double intakePower = 0;

    private final ElapsedTime driveTimer = new ElapsedTime();
    private final ElapsedTime autoTimer = new ElapsedTime();

    private DcMotor leftFrontDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightBackDrive = null;
    private DcMotorEx launcher = null;
    private DcMotor intake = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo windmillServo = null;

    private enum AutonomousState {
        LAUNCH,
        STRAFE_LEFT_1,
        DRIVE_FORWARD,
        PARK,
        COMPLETE
    }


    private AutonomousState autonomousState;


    @Override
    public void init() {

        side = isBlue ? -1 : 1;
        autonomousState = AutonomousState.LAUNCH;

        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class,"right_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class,"left_back_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");
        intake = hardwareMap.get(DcMotor.class, "intake");
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class, "windmillServo");
        leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);

        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontDrive.setZeroPowerBehavior(BRAKE);
        rightFrontDrive.setZeroPowerBehavior(BRAKE);
        leftBackDrive.setZeroPowerBehavior(BRAKE);
        rightBackDrive.setZeroPowerBehavior(BRAKE);
        intake.setZeroPowerBehavior(BRAKE);


        launcher.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        launcher.setDirection(DcMotor.Direction.REVERSE);
        launcher.setZeroPowerBehavior(BRAKE);


        leftIntakeServo.setPower(0);
        rightIntakeServo.setPower(0);
        windmillServo.setPower(0);

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        leftIntakeServo.setDirection(DcMotorSimple.Direction.FORWARD);
        rightIntakeServo.setDirection(DcMotorSimple.Direction.REVERSE);
        windmillServo.setDirection(DcMotorSimple.Direction.FORWARD);


        // Tell the driver that initialization is complete.
        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void init_loop() {
    }

    @Override
    public void start() {
        autoTimer.reset();
        driveTimer.reset();
    }

    @Override
    public void loop() {


        switch (autonomousState) {

            case LAUNCH:
                launcher.setPower(launcherPowerPercentage / 100.0);

                if (autoTimer.seconds() < SPIN_UP_SECONDS) {
                    intakePower = 0;
                    leftIntakeServo.setPower(0);
                    rightIntakeServo.setPower(0);
                    windmillServo.setPower(0);
                } else if (autoTimer.seconds() < SPIN_UP_SECONDS + SHOOT_SECONDS) {
                    intakePower = 1.0;
                    leftIntakeServo.setPower(1.0);
                    rightIntakeServo.setPower(1.0);
                    windmillServo.setPower(1.0);
                } else {
                    launcher.setPower(0);
                    intakePower = 0;
                    leftIntakeServo.setPower(0);
                    rightIntakeServo.setPower(0);
                    windmillServo.setPower(0);
                    driveTimer.reset();
                    autonomousState = AutonomousState.STRAFE_LEFT_1;
                }
                telemetry.addData("Launcher Velocity", launcher.getVelocity());
                break;

            case STRAFE_LEFT_1:
                if(strafe(DRIVE_SPEED,side * -600,DistanceUnit.MM,0.5)){
                    resetDriveEncoders();
                    driveTimer.reset();
                    autonomousState = AutonomousState.DRIVE_FORWARD;
                }
                break;

            case DRIVE_FORWARD:
                // Drive Forward to 600 mm
                if (drive(DRIVE_SPEED, 1200, DistanceUnit.MM, 0.5)) {
                    resetDriveEncoders();
                    driveTimer.reset();
                    autonomousState = AutonomousState.PARK;
                }
                break;

            case PARK:
                //drive Backward to the garden and then park
                if(strafe(DRIVE_SPEED, side * -600,DistanceUnit.MM,0.5))
                {
                    autonomousState = AutonomousState.COMPLETE;
                }
                break;


            case COMPLETE:
                intakePower = 0;
                leftFrontDrive.setPower(0);
                rightFrontDrive.setPower(0);
                leftBackDrive.setPower(0);
                rightBackDrive.setPower(0);


                launcher.setPower(0);
                intake.setPower(0);
                leftIntakeServo.setPower(0);
                rightIntakeServo.setPower(0);
                windmillServo.setPower(0);


                telemetry.addLine("Auto Complete!");
                break;
        }


        intake.setPower(intakePower);

    }

    @Override
    public void stop() {
    }


    void launch(boolean input) {
        if (input) {
            launcher.setPower(launcherPowerPercentage / 100.0);
            intakePower = 1.0;
            leftIntakeServo.setPower(1.0);
            rightIntakeServo.setPower(1.0);
            windmillServo.setPower(1.0);
        } else {
            launcher.setPower(0);
            intakePower = 0;
            leftIntakeServo.setPower(0);
            rightIntakeServo.setPower(0);
            windmillServo.setPower(0);
        }
    }

    void resetDriveEncoders()
    {
        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

    }

    boolean strafe(double speed, double distance, DistanceUnit distanceUnit, double holdSeconds)
    {
        final double TOLERANCE_MM = 10;
        double targetPosition = (distanceUnit.toMm(distance) * TICKS_PER_MM);

        leftFrontDrive.setTargetPosition((int) targetPosition);
        rightFrontDrive.setTargetPosition((int) -targetPosition);
        leftBackDrive.setTargetPosition((int) -targetPosition);
        rightBackDrive.setTargetPosition((int)targetPosition);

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
                        Math.abs(-targetPosition - rightFrontDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM) &&
                        Math.abs(-targetPosition - leftBackDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM) &&
                        Math.abs(targetPosition - rightBackDrive.getCurrentPosition()) <= (TOLERANCE_MM * TICKS_PER_MM);

        if(!allMotorsAtTarget)
        {
            driveTimer.reset();
        }

        return allMotorsAtTarget && driveTimer.seconds() > holdSeconds;

    }
    boolean drive(double speed, double distance, DistanceUnit distanceUnit, double holdSeconds) {
        final double TOLERANCE_MM = 10;

        double targetPosition = (distanceUnit.toMm(distance) * TICKS_PER_MM);


        leftFrontDrive.setTargetPosition((int) targetPosition);
        rightFrontDrive.setTargetPosition((int) targetPosition);
        leftBackDrive.setTargetPosition((int)targetPosition);
        rightBackDrive.setTargetPosition((int)targetPosition);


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


        if (!allMotorsAtTarget) {
            driveTimer.reset();
        }

        return allMotorsAtTarget && driveTimer.seconds() > holdSeconds;


    }

}
