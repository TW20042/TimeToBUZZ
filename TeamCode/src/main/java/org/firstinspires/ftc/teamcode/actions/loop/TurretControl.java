package org.firstinspires.ftc.teamcode.actions.loop;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.TurretSystem;
@Config
public class TurretControl extends LoopAction {
    TurretSystem turretSystem;
    PedroMovingSystem pedroMovingSystem;
    Telemetry telemetry;
    private boolean offsetStateLeft = false;
    private boolean offsetStateRight = false;
    private double offset = 0;
    Gamepad gamepad1;
    @Override
    public void setContext(RobotContext robotContext) {
        this.turretSystem = robotContext.turretSystem;
        this.pedroMovingSystem = robotContext.pedroMovingSystem;
        this.telemetry = robotContext.telemetry;
        this.gamepad1 = robotContext.gamepad1;
    }

    @Override
    public void start() {
        if(pedroMovingSystem.getPose().x() < 72) pedroMovingSystem.alliance = 2;
        else pedroMovingSystem.alliance = 0;

    }

    @Override
    public void update() {
        double tFlight = pedroMovingSystem.getFlightTime();
        double heading = Math.toDegrees(pedroMovingSystem.follower.pose().heading());

        double[] deltas = calculateSWMDelta(tFlight);
        double X = deltas[0];
        double Y = deltas[1];

        double angle = Math.toDegrees(Math.atan2(Y, X));
        angle = (angle + offset) - heading + 180;
        angle += angle < 0? 360 : 0;

        if(gamepad1.dpad_left){
            if(!offsetStateLeft){
                offset -= 1;
                offsetStateLeft = true;
            }
        } else offsetStateLeft = false;
        if(gamepad1.dpad_right){
            if(!offsetStateRight){
                offset += 1;
                offsetStateRight = true;
            }
        } else offsetStateRight = false;

        turretSystem.setTarget(angle);
    }
    private double[] calculateSWMDelta(double tFlight){
        double[] deltas = pedroMovingSystem.calculateDelta();
        double x = deltas[0], y = deltas[1];

        double vx = pedroMovingSystem.follower.velocity().vx;
        double vy = pedroMovingSystem.follower.velocity().vy;

        return  new double[] {x - vx * tFlight, y - vy * tFlight};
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