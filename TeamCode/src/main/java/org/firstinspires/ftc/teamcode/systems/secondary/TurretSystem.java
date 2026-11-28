package org.firstinspires.ftc.teamcode.systems.secondary;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;
import org.firstinspires.ftc.teamcode.systems.System;

public class TurretSystem extends System {
    public final SecondaryMotor turret;
    private double lastError = 0;
    private double target = 0;
    public TurretSystem(RobotContext context){
        this.turret = context.turret;
    }
    public void setTarget(double target){
        this.target = target;
    }
    @Override
    public void update(){
        if(Math.abs(turret.motor.getCurrentPosition() - 529) > 4288){
            this.target -= Math.signum(turret.motor.getCurrentPosition()) * 360;
        }
        double kp = 0.015;
        double kd = 0.006;

        double error = this.target - ((double) (turret.motor.getCurrentPosition() - 529)/ 1057 * 360);

        double differential = error - lastError;


        double p = error * kp;
        double d = differential * kd;

        lastError = error;

        double out = p + d;

        turret.control(out);
    }
}
