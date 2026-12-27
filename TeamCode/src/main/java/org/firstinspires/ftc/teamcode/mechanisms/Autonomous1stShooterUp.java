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
public class Autonomous1stShooterUp extends OpMode {

    // Using gamepads to control forward or sideways movement
    // Using if / else options to choose from Moving Forward / Backward /Sideways, keeping other zero

    double launcherPowerPercentage = 47.0;

    final double DRIVE_SPEED = 0.5;
    final double WHEEL_DIAMETER_MM = 96;
    final double ENCODER_TICKS_PER_REV = 537.7;
    final double TICKS_PER_MM = (ENCODER_TICKS_PER_REV / (WHEEL_DIAMETER_MM * Math.PI));
    double intakePower = 0;

    private boolean isRed = true;
    private boolean driveStepInitialized = false;


    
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

    private enum AutonomousState
    {

        LAUNCH,
        DRIVE_FORWARD_1,
        STRAFE_1,
        DRIVE_FORWARD_2,
        STRAFE_2,
        COMPLETE

    }

    private AutonomousState autonomousState;

    @Override
    public void init()
    {

             autonomousState = AutonomousState.LAUNCH;

             leftFrontDrive = hardwareMap.get(DcMotor.class,"left_front_drive");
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


        telemetry.addData("Status: ","Initialized");


    }


    @Override
    public void init_loop()
   {

       if(gamepad1.b)
        {
           isRed = true;
        }
       else if(gamepad1.x)
          {
             isRed = false;
          }


        telemetry.addData("Alliance", isRed ? "RED (Press X for Blue)" : "BLUE (Press B for Red)");
        telemetry.update();
    }

    @Override
    public void start()
    {
        driveTimer.reset();
        autoTimer.reset();
        driveStepInitialized = false;
    }

     public void loop()
     {
         int alliance_sign = 0;

         if(isRed)
         {
             alliance_sign = 1;
         }
         else {
             alliance_sign = -1;
         }

         switch (autonomousState) {

             case LAUNCH:
                 if (autoTimer.seconds() < 3.0) {
                     launch(true);
                 } else {
                     launch(false);
                     autonomousState = AutonomousState.DRIVE_FORWARD_1;
                 }
                 break;

             case DRIVE_FORWARD_1:

                 //launcher.setPower(launcherPowerPercentage / 100.0);
                 if (drive(DRIVE_SPEED, 0, -200, DistanceUnit.MM, 0.5)) {
                     autoTimer.reset();
                     autonomousState = AutonomousState.STRAFE_1;
                 }
                 break;


             case STRAFE_1:
                 if (drive(DRIVE_SPEED, 400 * alliance_sign, 0, DistanceUnit.MM, 0.2)) {
                     autonomousState = AutonomousState.DRIVE_FORWARD_2;
                 }
                 break;

             case DRIVE_FORWARD_2:
                 if (drive(DRIVE_SPEED, 0, -1800, DistanceUnit.MM, 0.2)) {
                     autonomousState = AutonomousState.STRAFE_2;
                 }
                 break;

             case STRAFE_2:
                 if (drive(DRIVE_SPEED, 500 * alliance_sign, 0, DistanceUnit.MM, 0.2)) {
                     autonomousState = AutonomousState.COMPLETE;
                 }
                 break;

             case COMPLETE:
                 stopDriveMotors();
                 launch(false);
                 break;

         }
         intake.setPower(intakePower);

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


boolean drive(double speed, double xDistance, double yDistance, DistanceUnit distanceUnit, double holdSeconds)
{
    final double TOLERANCE_MM = 10;

    if (!driveStepInitialized) {
        resetDriveEncoders();
        driveTimer.reset();
        driveStepInitialized = true;
    }

    double left_stick_x = 0;
    double left_stick_y = 0;

    if (yDistance > 0) {
        left_stick_y = 1.0;
        left_stick_x = 0.0;
    } else if (yDistance < 0) {
        left_stick_y = -1.0;
        left_stick_x = 0.0;
    } else if (xDistance > 0) {
        left_stick_x = 1.0;
        left_stick_y = 0.0;
    } else if (xDistance < 0) {
        left_stick_x = -1.0;
        left_stick_y = 0.0;
    }

    double activeDistance = (yDistance != 0) ? Math.abs(yDistance) : Math.abs(xDistance);
    double targetTicks = distanceUnit.toMm(activeDistance) * TICKS_PER_MM;

    double currentTicks = (
            Math.abs(leftFrontDrive.getCurrentPosition()) +
                    Math.abs(rightFrontDrive.getCurrentPosition()) +
                    Math.abs(leftBackDrive.getCurrentPosition()) +
                    Math.abs(rightBackDrive.getCurrentPosition())
    ) / 4.0;

    boolean atTarget = currentTicks >= (targetTicks - (TOLERANCE_MM * TICKS_PER_MM));

    if (!atTarget) {
        mecanumDrive(left_stick_y * speed, left_stick_x * speed, 0);
        driveTimer.reset();
        return false;
    } else {
        stopDriveMotors();
        if (driveTimer.seconds() > holdSeconds) {
            driveStepInitialized = false;
            return true;
        }
        return false;
    }

}

    void mecanumDrive(double forward, double strafe, double rotate) {
        double leftFrontPower = forward + strafe + rotate;
        double rightFrontPower = forward - strafe - rotate;
        double leftBackPower = forward - strafe + rotate;
        double rightBackPower = forward + strafe - rotate;

        double max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
        max = Math.max(max, Math.abs(leftBackPower));
        max = Math.max(max, Math.abs(rightBackPower));

        if (max > 1.0) {
            leftFrontPower /= max;
            rightFrontPower /= max;
            leftBackPower /= max;
            rightBackPower /= max;
        }

        leftFrontDrive.setPower(leftFrontPower);
        rightFrontDrive.setPower(rightFrontPower);
        leftBackDrive.setPower(leftBackPower);
        rightBackDrive.setPower(rightBackPower);
    }

    void resetDriveEncoders() {
        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    void stopDriveMotors() {
        leftFrontDrive.setPower(0);
        rightFrontDrive.setPower(0);
        leftBackDrive.setPower(0);
        rightBackDrive.setPower(0);
    }
}
