package org.firstinspires.ftc.teamcode.actions.loop;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.secondary.GrabSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.ShootingSystem;
import org.firstinspires.ftc.teamcode.utils.PowerSupplier;

public class GrabControl extends LoopAction {
    GrabSystem grabSystem;
    ShootingSystem shootingSystem;
    Gamepad gamepad2;
    Gamepad gamepad1;
    @Override
    public void setContext(RobotContext robotContext) {
        PowerSupplier.setHardwareMap(robotContext.hardwareMap);
        this.grabSystem = robotContext.grabSystem;
        this.shootingSystem = robotContext.shootingSystem;
        this.gamepad2 = robotContext.gamepad2;
        this.gamepad1 = robotContext.gamepad1;
    }

    @Override
    public void start() {}

    @Override
    public void update() {
        grabSystem.setPower(gamepad1.right_trigger + gamepad2.right_trigger);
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
