package org.firstinspires.ftc.teamcode.systems.secondary;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.systems.System;
import org.firstinspires.ftc.teamcode.utils.ServoHub;

public class FlowerSystem extends System {
    ServoHub servoHub;
    double lastPos = -1;
    double target = 0.83;
    public FlowerSystem(RobotContext robotContext){
        this.servoHub = robotContext.servoHub;
    }
    public void setTarget(double target){
        this.target = target;
    }
    @Override
    public void update() {
        if (target != lastPos) {
            servoHub.setPosition("flower", target);
            lastPos = target;
        }
    }
}
