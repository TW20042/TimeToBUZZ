package org.firstinspires.ftc.teamcode.actions.loop;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.secondary.GrabSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.LockersSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.ShootingSystem;
import org.firstinspires.ftc.teamcode.utils.PowerSupplier;

public class LockersControl extends LoopAction {
    LockersSystem lockersSystem;
    Gamepad gamepad2;
    @Override
    public void setContext(RobotContext robotContext) {
        this.lockersSystem = robotContext.lockersSystem;
        this.gamepad2 = robotContext.gamepad2;
    }

    @Override
    public void start() {
    }

    @Override
    public void update() {
        double targetLeft = gamepad2.right_bumper ? 0.5 : 0.06;
        double targetRight = gamepad2.right_bumper ? 0.0 : 0.22;
        lockersSystem.setTarget(targetLeft, targetRight);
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
