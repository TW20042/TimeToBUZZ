package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.photon.PhotonCore;

import org.firstinspires.ftc.teamcode.utils.ServoHub;

@TeleOp(name = "testTeleOp")
public class testTeleOp extends LinearOpMode {
    private MultipleTelemetry multi_telemetry;
    //DcMotorEx turret;;

    @Override
    public void runOpMode() {
        multi_telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        PhotonCore.PARALLELIZE_SERVOS = false;
        PhotonCore.experimental.setMaximumParallelCommands(8);
        PhotonCore.enable();
        ServoHub servoHub = new ServoHub(hardwareMap).buildServos("servo_left",
                                                            "servo_right", "flower");
        servoHub.getServo("flower").setDirection(Servo.Direction.REVERSE);
        servoHub.getServo("flower").scaleRange(0, 0.2);

        waitForStart();

        while (opModeIsActive()) {
            if(gamepad1.right_bumper){
                servoHub.setPosition("servo_left", 0.5);
                servoHub.setPosition("servo_right", 0);
            } else{
                servoHub.setPosition("servo_left", 0.06);
                servoHub.setPosition("servo_right", 0.22);
            }
            if(gamepad1.left_bumper){
                servoHub.setPosition("flower", 0);
            } else{
                servoHub.setPosition("flower", 0.83);
            }
        }
    }
}
