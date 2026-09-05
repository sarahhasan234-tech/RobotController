package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrivev3;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

//Buld code is from Pratt's MecanumDrive code
//and take out the imu portion since it's not needed from ArcadeDrive
//@Disabled
@TeleOp
public class ArcadeRobotOrientationECL extends OpMode {
    ArcadeDrivev3 drive = new ArcadeDrivev3();
    double forward, strafe, rotate;

    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {

    }
}
