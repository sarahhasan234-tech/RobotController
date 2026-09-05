package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.teamcode.mechanisms.DcMotorPractice;
import org.firstinspires.ftc.teamcode.mechanisms.TestBench1;
import org.firstinspires.ftc.teamcode.mechanisms.TestBenchIMU;
//import org.firstinspires.ftc.teamcode.mechanisms.TestBenchMotor;

@Disabled
@TeleOp
public class IMUPractice extends OpMode {
    TestBenchIMU bench = new TestBenchIMU();
    TestBench1 motorStuff = new TestBench1();
    @Override
    public void init() {
        double motorSpeed = 0;
        bench.init(hardwareMap);
        motorStuff.init(hardwareMap);
        motorStuff.setMotorSpeed(motorSpeed);

    }

    @Override
    public void loop() {
        double AngleDegree = bench.getHeading(AngleUnit.RADIANS);

        telemetry.addData("heading", bench.getHeading(AngleUnit.RADIANS));
        if (AngleDegree < 0.5 && AngleDegree > -0.5) {
            motorStuff.setMotorSpeed(0);
        } else if (AngleDegree < -0.5) {
            motorStuff.setMotorSpeed(1);
        } else if (AngleDegree > 0.5) {
            motorStuff.setMotorSpeed(-1);
        }


    }
}
