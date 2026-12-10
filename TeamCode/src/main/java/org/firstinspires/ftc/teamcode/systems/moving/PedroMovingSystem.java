package org.firstinspires.ftc.teamcode.systems.moving;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.libs.pedro.Constants;
import org.firstinspires.ftc.teamcode.systems.System;

import java.util.List;

public class PedroMovingSystem extends System {
    public final Follower follower;
    public int alliance = 2;
    public PedroMovingSystem(HardwareMap hardwareMap){
        this.follower = Constants.create(hardwareMap);
    }
    public void setPose(Pose pose){
        follower.setPose(pose);
    }
    public void follow(Path path){follower.follow(path);}
    public boolean isBusy(){
        return follower.isBusy();
    }
    public Pose getPose(){
        return follower.pose();
    }
    public double getDistance(){
        double[] deltas = calculateDelta();
        if (Double.isNaN(deltas[0]) || Double.isNaN(deltas[1])) return 0.0;
        return Math.sqrt(deltas[0] * deltas[0] + deltas[1] * deltas[1]);
    }
    public double[] getTgAndCtg(double deltaHeight){
        double distance = getDistance();
        return new double[] {deltaHeight / distance, distance / deltaHeight};
    }
    public double[] calculateDelta(){
        Pose pose = getPose();
        double x = pose.x(), y = pose.y();
        if (Double.isNaN(x) || Double.isNaN(y)) return new double[]{0, 0};
        int sectored_mask = (alliance) |
                (y < 72? 1 : 0);

        double[] sectored_target = switch(sectored_mask){
            case 3 -> new double[] {54, 52.8};
            case 2 -> new double[] {54, 91.2};
            case 1 -> new double[] {87, 52.8};
            default -> new double[] {87, 91.2};
        };

        return new double[] {sectored_target[0] - x,
                sectored_target[1] - y};
    }
    //TODO: rewrite formula
    public double getFlightTime(){
        double distance = getDistance();
        if (Double.isNaN(distance) || Double.isInfinite(distance)) return 0.0;
        double value = (2.0 * Math.tan(Math.toRadians(35)) * distance - 44.0) / 386.1;
        if (value <= 0) return 0.0;
        return Math.sqrt(value);
    }
    @Override
    public void update() {
        follower.update();
    }
}
