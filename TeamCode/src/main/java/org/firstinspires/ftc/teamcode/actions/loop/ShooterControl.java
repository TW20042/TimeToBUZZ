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
    public void start() {
    }

    @Override
    public void update() {
        shootingSystem.setCoeffs(0.0005, 0.00036, 0.02);
        //TODO rewrite formula
//        double s = pedroMovingSystem.getDistance();
//        double tFlight = pedroMovingSystem.getFlightTime();
//        double velocity = tFlight < 0.0001? 0 : s * 28 * 1.31 /
//                (tFlight * Math.cos(Math.toRadians(35)) * 3.14 * 3.78);
//        if(velocity > 759) velocity = 761;
//        if(velocity < 700) velocity = 700;
        shootingSystem.setVelocity(750);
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
