package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.canvas.Canvas;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.actions.sync.PedroMovingTo;
import org.firstinspires.ftc.teamcode.libs.pedro.DashboardDrawer;

@Config
@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name="MainAutonomous")
public class Autonomous extends LinearOpMode {
    MultipleTelemetry multi_telemetry = new MultipleTelemetry(telemetry,
            FtcDashboard.getInstance().getTelemetry());

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, telemetry, gamepad1, gamepad2, this)
                .setOdometry();

        /* first variant drive (two flower)
        robot.pedroMovingSystem.setPose(new Pose(48, 0, 0));
        PoseFactory poseFactory = PoseFactory.degrees();

        Pose pose1 = poseFactory.of(48, 0, 0);
        Pose pose2 = poseFactory.of(48, 24, 180);
        Pose pose3 = poseFactory.of(24, 24, 180);
        Pose pose4 = poseFactory.of(12, 36, 180);
        Pose pose5 = poseFactory.of(24, 84, 90);
        Pose pose6 = poseFactory.of(36, 108, 90);
        Pose pose7 = poseFactory.of(1.7, 96, 90);

        Path path1 = Paths.line(pose1, pose2).linear(pose1, pose2);
        Path path2 = Paths.line(pose2, pose3).linear(pose2, pose3);
        Path path3 = Paths.line(pose3, pose4).linear(pose3, pose4);
        Path path4 = Paths.line(pose4, pose5).linear(pose4, pose5);
        Path path5 = Paths.line(pose5, pose6).linear(pose5, pose6);
        Path path6 = Paths.line(pose6, pose7).linear(pose6, pose7);

        robot.doAction(new PedroMovingTo(path1));
        robot.doAction(new PedroMovingTo(path2));
        robot.doAction(new PedroMovingTo(path3));
        robot.doAction(new PedroMovingTo(path4));
        robot.doAction(new PedroMovingTo(path5));
        robot.doAction(new PedroMovingTo(path6));
        */

        /* second variant drive (one flower)
        robot.pedroMovingSystem.setPose(new Pose(48,0, 0));
        PoseFactory poseFactory = PoseFactory.degrees();

        Pose pose1 = poseFactory.of(48, 0, 0);
        Pose pose2 = poseFactory.of(48,24, 180);
        Pose pose3 = poseFactory.of(24, 24, 180);
        Pose pose4 = poseFactory.of(12, 36, 180);

        Path path1 = Paths.line(pose1, pose2).linear(pose1, pose2);
        Path path2 = Paths.line(pose2, pose3).linear(pose2, pose3);
        Path path3 = Paths.line(pose3, pose4).linear(pose3, pose4);

        robot.doAction(new PedroMovingTo(path1));
        robot.doAction(new PedroMovingTo(path2));
        robot.doAction(new PedroMovingTo(path3));
        */

        // just drive forward (moving to one cell)
        robot.pedroMovingSystem.setPose(new Pose(48, 0, 0));
        PoseFactory poseFactory = PoseFactory.degrees();

        Pose pose1 = poseFactory.of(48, 0, 0);
        Pose pose2 = poseFactory.of(48, 24, 0);

        Path path1 = Paths.line(pose1, pose2);
        robot.doAction(new PedroMovingTo(path1));


        waitForStart();
        while(opModeIsActive() && !robot.isFinished()){
            robot.update();

            DashboardDrawer.drawRobot(robot.pedroMovingSystem.follower.pose());
        }

        robot.stop();
    }
}
