package org.firstinspires.ftc.teamcode.actions.loop;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.TurretSystem;
@Config
public class TurretControl extends LoopAction {
    TurretSystem turretSystem;
    PedroMovingSystem pedroMovingSystem;
    @Override
    public void setContext(RobotContext robotContext) {
        this.turretSystem = robotContext.turretSystem;
        this.pedroMovingSystem = robotContext.pedroMovingSystem;
    }

    @Override
    public void start() {}

    @Override
    public void update() {
        double tFlight = pedroMovingSystem.getFlightTime();
        double heading = Math.toDegrees(pedroMovingSystem.follower.pose().heading());

        double[] deltas = calculateSWMDelta(tFlight);
        double X = deltas[0];
        double Y = deltas[1];

        double angle = Math.toDegrees(Math.atan2(Y, X));
        angle -= heading;
        turretSystem.setTarget(angle);
    }
    private double[] calculateSWMDelta(double tFlight){
        double[] deltas = pedroMovingSystem.calculateDelta();
        double x = deltas[0], y = deltas[1];

        double vx = pedroMovingSystem.follower.velocity().vx;
        double vy = pedroMovingSystem.follower.velocity().vy;

        return  new double[] {x + vx * tFlight, y + vy * tFlight};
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