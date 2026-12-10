package org.firstinspires.ftc.teamcode.actions.sync;

import com.pedropathing.paths.Path;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.SyncAction;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.GrabSystem;

public class GrabAsSync extends SyncAction {
    private GrabSystem grabSystem;
    double start = 0;
    @Override
    public void setContext(RobotContext robotContext) {
        this.grabSystem = robotContext.grabSystem;
    }

    @Override
    public void start() {
        start = System.currentTimeMillis();
    }

    @Override
    public void update() {
        grabSystem.setPower(0.97);
    }

    @Override
    public void stop() {
    }

    @Override
    public boolean isFinished() {
        return System.currentTimeMillis() - start >= 5000;
    }

    @Override
    public boolean isFailed() {
        return false;
    }

    @Override
    public void doIfFailed() {

    }
}
