package org.firstinspires.ftc.teamcode.systems.secondary;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;
import org.firstinspires.ftc.teamcode.systems.System;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.utils.PowerSupplier;

public class ShootingSystem extends System {
    private final SecondaryMotor shooterUp;
    private final SecondaryMotor shooterDown;
    private final PedroMovingSystem pedroMovingSystem;
    public double velocity = 28;
    private double kP, kV, kS;
    public ShootingSystem(RobotContext context){
        this.pedroMovingSystem = context.pedroMovingSystem;
        this.shooterUp = context.shooterUp;
        this.shooterDown = context.shooterDown;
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
        double[] TgCtg = pedroMovingSystem.getTgAndCtg(45);
        double tg = TgCtg[0], ctg = TgCtg[1];
        double errorUp = (velocity * tg) - shooterUp.getVelocity();
        double errorDown = (velocity * ctg) - shooterDown.getVelocity();

        double F = (kV * velocity) + (kS * Math.signum(velocity));
        double P_up = errorUp * kP;
        double P_down = errorDown * kP;

        double powerUp = Math.max(0, Math.min(F + P_up, 1));
        double powerDown = Math.max(0, Math.min(F + P_down, 1));

        shooterUp.control(PowerSupplier.supplyVoltage(powerUp, 12.5));
        shooterDown.control(PowerSupplier.supplyVoltage(powerDown, 12.5));
    }
    //TODO: "IS READY" needs to be refactored
    public boolean isReady(){
        return true;
    }
}
