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
        return Math.sqrt(Math.pow(deltas[0], 2) + Math.pow(deltas[1], 2));
    }
    public double getFlightTime(){
        return Math.sqrt((2 * Math.tan(Math.toRadians(35)) * getDistance() - 55) / 10);
    }
    public double[] calculateDelta(){
        int sectored_mask = (getPose().x() < 72? 2 : 0) |
                (getPose().y() < 72? 1 : 0);

        double[] sectored_target = switch(sectored_mask){
            case 3 -> new double[] {60, 52.8};
            case 2 -> new double[] {60, 91.2};
            case 1 -> new double[] {84, 52.8};
            default -> new double[] {84, 91.2};
        };

        return new double[] {sectored_target[0] - getPose().x(),
                                sectored_target[1] - getPose().y()};
    }
    @Override
    public void update() {
        follower.update();
    }
}
