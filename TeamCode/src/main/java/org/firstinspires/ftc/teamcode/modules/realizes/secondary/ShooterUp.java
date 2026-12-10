package org.firstinspires.ftc.teamcode.modules.realizes.secondary;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.modules.abstractions.SecondaryMotor;

public class ShooterUp extends SecondaryMotor {
    DcMotorEx shooterUp;
    @Override
    public void control(double power) {
        shooterUp.setPower(power);
    }

    @Override
    public void initClasses(HardwareMap hardwareMap, Telemetry telemetry, LinearOpMode L) {
        this.hardwareMap = hardwareMap;
        this.telemetry = telemetry;
        this.L = L;
        this.shooterUp = hardwareMap.get(DcMotorEx.class, "shooter_up");
        this.shooterUp.setDirection(DcMotorSimple.Direction.FORWARD);
    }
    @Override
    public void setMode(DcMotor.RunMode mode){
        this.shooterUp.setMode(mode);
    }

    @Override
    public double getVelocity() {
        return shooterUp.getVelocity();
    }
}
