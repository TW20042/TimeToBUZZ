package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.photon.PhotonCore;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.actions.loop.FlowerControl;
import org.firstinspires.ftc.teamcode.actions.loop.GrabControl;
import org.firstinspires.ftc.teamcode.actions.loop.LockersControl;
import org.firstinspires.ftc.teamcode.actions.loop.RobotCentricControl;
import org.firstinspires.ftc.teamcode.actions.loop.ShooterControl;
import org.firstinspires.ftc.teamcode.actions.loop.TurretControl;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Grab;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.ShooterUp;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.Turret;
import org.firstinspires.ftc.teamcode.modules.realizes.wheelbase.MecanumWheelbase;
import org.firstinspires.ftc.teamcode.modules.realizes.secondary.ShooterDown;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="MainTeleOp")
public class TeleOp extends LinearOpMode {
    MecanumWheelbase wheelbase = new MecanumWheelbase();
    Turret turret = new Turret();
    ShooterUp shooterUp = new ShooterUp();
    ShooterDown shooterDown = new ShooterDown();
    Grab grab = new Grab();
    MultipleTelemetry multi_telemetry = new MultipleTelemetry(telemetry,
            FtcDashboard.getInstance().getTelemetry());

    @Override
    public void runOpMode() {
        PhotonCore.PARALLELIZE_SERVOS = false;
        PhotonCore.experimental.setMaximumParallelCommands(8);
        PhotonCore.enable();

        Robot robot = new Robot(hardwareMap, multi_telemetry, gamepad1, gamepad2, this)
                .setWheelbase(wheelbase)
                .setOdometry()
                .buildShooter(shooterUp, shooterDown, turret)
                .buildGrab(grab)
                .buildServos("servo_left",  "servo_right", "flower");
        robot.servoHub.getServo("flower").setDirection(Servo.Direction.REVERSE);

        RobotCentricControl robotCentricControl = new RobotCentricControl();
        GrabControl grabControl = new GrabControl();
        TurretControl turretControl = new TurretControl();
        ShooterControl shooterControl = new ShooterControl();
        LockersControl lockersControl = new LockersControl();
        FlowerControl flowerControl = new FlowerControl();

        robot.doAction(robotCentricControl);
        robot.doAction(grabControl);
        robot.doAction(turretControl);
        robot.doAction(shooterControl);
        robot.doAction(lockersControl);
        robot.doAction(flowerControl);

        waitForStart();

        while (opModeIsActive() && !robot.isFinished()) {
            robot.update();
        }

        robot.stop();
    }
}
