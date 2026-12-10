package org.firstinspires.ftc.teamcode.modules.realizes.secondary;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;

public class ShooterDown extends SecondaryMotor {
    DcMotorEx shooterDown;
    @Override
    public void control(double power) {
        shooterDown.setPower(power);
    }

    @Override
    public void initClasses(HardwareMap hardwareMap, Telemetry telemetry, LinearOpMode L) {
        this.hardwareMap = hardwareMap;
        this.telemetry = telemetry;
        this.L = L;
        this.shooterDown = hardwareMap.get(DcMotorEx.class, "shooter_down");
        this.shooterDown.setDirection(DcMotorSimple.Direction.REVERSE);
    }
    @Override
    public void setMode(DcMotor.RunMode mode){
        this.shooterDown.setMode(mode);
    }

    @Override
    public double getVelocity() {
        return shooterDown.getVelocity();
    }
}
