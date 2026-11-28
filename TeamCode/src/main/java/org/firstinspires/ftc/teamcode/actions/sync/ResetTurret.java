package org.firstinspires.ftc.teamcode.actions.sync;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.RobotContext;
import org.firstinspires.ftc.teamcode.actions.LoopAction;
import org.firstinspires.ftc.teamcode.systems.moving.PedroMovingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.ShootingSystem;
import org.firstinspires.ftc.teamcode.systems.secondary.TurretSystem;
@Config
public class ResetTurret extends LoopAction {
    TurretSystem turretSystem;
    @Override
    public void setContext(RobotContext robotContext) {
        this.turretSystem = robotContext.turretSystem;
    }

    @Override
    public void start() {
        this.turretSystem.turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.turretSystem.turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    @Override
    public void update() {}

    @Override
    public void stop() {}

    @Override
    public boolean isFinished() {
        return true;
    }

    @Override
    public boolean isFailed() {
        return false;
    }

    @Override
    public void doIfFailed() {

    }
}