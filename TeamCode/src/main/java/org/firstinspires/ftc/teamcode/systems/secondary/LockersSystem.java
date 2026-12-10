package org.firstinspires.ftc.teamcode.systems.secondary;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.systems.System;
import org.firstinspires.ftc.teamcode.utils.ServoHub;

public class LockersSystem extends System {
    ServoHub servoHub;
    double lastLeftPos = -1;
    double lastRightPos = -1;
    double targetLeft = 0.06;
    double targetRight = 0.22;
    public LockersSystem(RobotContext robotContext){
        this.servoHub = robotContext.servoHub;
    }
    public void setTarget(double targetLeft, double targetRight){
        this.targetLeft = targetLeft;
        this.targetRight = targetRight;
    }
    @Override
    public void update() {
        if (targetLeft != lastLeftPos) {
            servoHub.setPosition("servo_left", targetLeft);
            lastLeftPos = targetLeft;
        }
        if (targetRight != lastRightPos) {
            servoHub.setPosition("servo_right", targetRight);
            lastRightPos = targetRight;
        }
    }
}
