package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.outoftheboxrobotics.photoncore.Photon;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.actions.loop.GrabControl;
import org.firstinspires.ftc.teamcode.actions.loop.RobotCentricControl;
import org.firstinspires.ftc.teamcode.actions.loop.ShooterControl;
import org.firstinspires.ftc.teamcode.actions.loop.TurretControl;
import org.firstinspires.ftc.teamcode.libs.pedro.DashboardDrawer;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Grab;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Shooter;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Turret;
import org.firstinspires.ftc.teamcode.modules.realizes.wheelbase.MecanumWheelbase;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="MainTeleOp")
@Photon
public class TeleOp extends LinearOpMode {
    MecanumWheelbase wheelbase = new MecanumWheelbase();
    Turret turret = new Turret();
    Shooter shooter = new Shooter();
    Grab grab = new Grab();
    MultipleTelemetry multi_telemetry = new MultipleTelemetry(telemetry,
            FtcDashboard.getInstance().getTelemetry());
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, multi_telemetry, gamepad1, gamepad2, this)
                .setWheelbase(wheelbase)
                .buildGrab(grab)
                .setOdometry()
                .buildShooter(shooter, turret);

        //robot.pedroMovingSystem.setPose(new Pose(0, 0, 0));

        RobotCentricControl robotCentricControl = new RobotCentricControl();
        GrabControl grabControl = new GrabControl();
        TurretControl turretControl = new TurretControl();
        ShooterControl shooterControl = new ShooterControl();

        robot.doAction(robotCentricControl);
        robot.doAction(grabControl);
        robot.doAction(turretControl);
        robot.doAction(shooterControl);

        waitForStart();
        while(opModeIsActive() && !robot.isFinished()){
            multi_telemetry.addData("Ready ", robot.shootingSystem.isReady());
            multi_telemetry.update();
            robot.update();
            DashboardDrawer.drawRobot(robot.pedroMovingSystem.follower.pose());
        }

        robot.stop();
    }
}