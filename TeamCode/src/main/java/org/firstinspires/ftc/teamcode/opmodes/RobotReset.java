package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.outoftheboxrobotics.photoncore.Photon;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.actions.sync.ResetTurret;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Turret;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name="Reset Robot")
@Photon
public class RobotReset extends LinearOpMode {
    Turret turret = new Turret();
    MultipleTelemetry multi_telemetry = new MultipleTelemetry(telemetry,
            FtcDashboard.getInstance().getTelemetry());
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, multi_telemetry, gamepad1, gamepad2, this)
                .buildTurretOnly(turret)
                        .setOdometry();

        robot.pedroMovingSystem.setPose(new Pose(7.9, 137.7, 0));
        robot.doAction(new ResetTurret());
        waitForStart();
        while(opModeIsActive() && !robot.isFinished()){
            robot.update();
        }
        multi_telemetry.addData("%s", "Reset and ready");
        multi_telemetry.update();
        robot.stop();
    }
}