package org.firstinspires.ftc.teamcode.mechanisms;
import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;



@TeleOp
public class BBTeleopMecanum extends OpMode {
    // Declare OpMode members.
    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;
    private DcMotorEx launcher = null;
    private DcMotor intake = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo windmillServo = null;


    //    public final int LAUNCHER_TARGET_VELOCITY = 3500;//2678 RPM
    public final int LAUNCHER_TARGET_VELOCITY = 2000;//6000 RPM


    public final int LAUNCHER_MIN_VELOCITY = 2500; //2571 RPM
    //public final int LAUNCHER_MIN_VELOCITY = 300; //2571 RPM


    double leftFrontPower;
    double rightFrontPower;
    double leftBackPower;
    double rightBackPower;




    double intakePower;


    double launcherPowerPercentage = 50.0;
    double windmillDirection = 1.0;
    boolean wasDpadUp = false;
    boolean wasDpadDown = false;
    boolean wasY = false;


    @Override
    public void init() {




        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "right_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "left_back_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");
        intake = hardwareMap.get(DcMotor.class, "intake");
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class,   "windmillServo");
        leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");




        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);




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


    }


    @Override
    public void loop() {


        mecanumDrive(-gamepad2.left_stick_y, gamepad2.left_stick_x, gamepad2.right_stick_x);


        if (gamepad1.dpad_up && !wasDpadUp) {
            launcherPowerPercentage += 5.0;
            if (launcherPowerPercentage > 100.0) {
                launcherPowerPercentage = 100.0;
            }
        }
        if (gamepad1.dpad_down && !wasDpadDown) {
            launcherPowerPercentage -= 5.0;
            if (launcherPowerPercentage < 0.0) {
                launcherPowerPercentage = 0.0;
            }
        }
        wasDpadUp = gamepad1.dpad_up;
        wasDpadDown = gamepad1.dpad_down;


        if (gamepad1.y && !wasY) {
            windmillDirection *= -1.0;
        }
        wasY = gamepad1.y;


        //intakePower = gamepad1.right_trigger - gamepad1.left_trigger;
        if(gamepad1.right_trigger > 0.1)
        {
            intakePower = 1.0;
            intake.setPower(intakePower);
            leftIntakeServo.setPower(intakePower);
            rightIntakeServo.setPower(intakePower);
            windmillServo.setPower(windmillDirection);
        }
        else
        {
            intakePower = 0;
            leftIntakeServo.setPower(intakePower);
            rightIntakeServo.setPower(intakePower);
            windmillServo.setPower(0);
        }


        launch();


        telemetry.addData("Launcher Power", "%.0f%%", launcherPowerPercentage);
        telemetry.addData("Launcher Velocity", launcher.getVelocity());
        telemetry.addData("Windmill Direction", windmillDirection > 0 ? "Forward" : "Reversed");
        telemetry.update();


//        intake.setPower(intakePower);
//        leftIntakeServo.setPower(intakePower);
//        rightIntakeServo.setPower(intakePower);


    }


    @Override
    public void stop() {
    }


    void mecanumDrive(double forward, double strafe, double rotate) {
        // forward = -forward;
        //strafe = -strafe;
        leftFrontPower = forward + strafe + rotate;
        rightFrontPower = forward - strafe - rotate;
        leftBackPower = forward - strafe + rotate;
        rightBackPower = forward + strafe - rotate;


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


    void launch() {
        launcher.setPower(launcherPowerPercentage / 100.0);
    }




}





