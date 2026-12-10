package org.firstinspires.ftc.teamcode.actions.sync;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.SyncAction;
import org.firstinspires.ftc.teamcode.systems.secondary.GrabSystem;

public class ShootAsSync extends SyncAction {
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
        if(System.currentTimeMillis() - start >= 10000){
            grabSystem.setPower(0.97);
        }
    }

    @Override
    public void stop() {
        grabSystem.setPower(0);
    }

    @Override
    public boolean isFinished() {
        return System.currentTimeMillis() - start >= 15000;
    }

    @Override
    public boolean isFailed() {
        return false;
    }

    @Override
    public void doIfFailed() {

    }
}
