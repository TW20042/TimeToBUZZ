package org.firstinspires.ftc.teamcode.actions.loop;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.localization.VisionSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.ShootingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.TurretSystem;
@Config
public class WebCamTelemetry extends LoopAction {

    VisionSystem visionSystem;
    Telemetry telemetry;

    @Override
    public void setContext(RobotContext robotContext) {
        this.visionSystem = robotContext.visionSystem;
        this.telemetry = robotContext.telemetry;
    }

    @Override
    public void start() {}

    @Override
    public void update() {
        if (visionSystem.pos == null) return;
        telemetry.addData("Pos X   (vision system)", visionSystem.pos[0]);
        telemetry.addData("Pos Y   (vision system)", visionSystem.pos[1]);
        telemetry.addData("Pos Z   (vision system)", visionSystem.pos[2]);
        telemetry.addData("Bearing (vision system)", visionSystem.pos[3]);
    }

    @Override
    public void stop() {}

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public boolean isFailed() {
        return false;
    }

    @Override
    public void doIfFailed() {

    }
}