package org.firstinspires.ftc.teamcode.systems.secondary;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;
import org.firstinspires.ftc.teamcode.systems.System;
@Config
public class TurretSystem extends System {
    public final SecondaryMotor turret;
    private double lastError = 0;
    public double target = 0;
    public static double kp = 0.039;
    public static double kd = 0.02;
    Telemetry telemetry;
    public TurretSystem(RobotContext context){
        this.turret = context.turret;
        this.telemetry = context.telemetry;
    }
    public void setTarget(double target){
        this.target = target;
    }
    @Override
    public void update(){

        double error = this.target -
                ((double) turret.motor.getCurrentPosition() / 1057.0 * 360.0);

        double p = error * kp;
        double d = (error - lastError) * kd;
        lastError = error;
        double out = p + d;
        out = Math.min(out, 0.79);
        if (Double.isNaN(out) || Double.isInfinite(out)) out = 0;
        turret.control(out);
    }
}
