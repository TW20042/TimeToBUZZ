package org.firstinspires.ftc.teamcode.systems.secondary;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;
import org.firstinspires.ftc.teamcode.systems.System;
import org.firstinspires.ftc.teamcode.utils.PowerSupplier;

public class ShootingSystem extends System {
    private final SecondaryMotor shooter;
    private double velocity = 525;
    private double kP, kV, kS;
    public ShootingSystem(RobotContext context){
        this.shooter = context.shooter;
    }
    public void setVelocity(double velocity){
        this.velocity = velocity;
    }
    public void setCoeffs(double kp, double kv, double ks){
        this.kP = kp;
        this.kV = kv;
        this.kS = ks;
    }
    @Override
    public void update(){
        double error = velocity - shooter.getVelocity();

        double F = (kV * velocity) + (kS * Math.signum(velocity));
        double P = error * kP;

        shooter.control(PowerSupplier.supplyVoltage(P + F, 12));
    }
    public boolean isReady(){
        return shooter.getVelocity() >= this.velocity;
    }
}
