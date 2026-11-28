package org.firstinspires.ftc.teamcode.actions.loop;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.ShootingSystem;

public class ShooterControl extends LoopAction {
    ShootingSystem shootingSystem;
    PedroMovingSystem pedroMovingSystem;
    Gamepad gamepad1;
    @Override
    public void setContext(RobotContext robotContext) {
        this.shootingSystem = robotContext.shootingSystem;
        this.pedroMovingSystem = robotContext.pedroMovingSystem;
        this.gamepad1 = robotContext.gamepad1;
    }

    @Override
    public void start() {}

    @Override
    public void update() {
        double s = pedroMovingSystem.getDistance();
        double tFlight = pedroMovingSystem.getFlightTime();
        double velocity = s * 28 / (tFlight * Math.cos(Math.toRadians(35)) * 2 * 3.14 * 3.78);
        shootingSystem.setVelocity(velocity);
    }

    @Override
    public void stop() {
        shootingSystem.setVelocity(0);
    }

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
