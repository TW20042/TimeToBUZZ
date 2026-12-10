package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.HashMap;

public class ServoHub  {
    HardwareMap hardwareMap;
    private final HashMap<String, Servo> servos = new HashMap<>();
    public ServoHub(HardwareMap hardwareMap){
        this.hardwareMap = hardwareMap;
    }
    public ServoHub buildServos(String... names) {
        for(String name : names){
            Servo servo = hardwareMap.get(Servo.class, name);
            servos.put(name, servo);
        }
        return this;
    }
    public void setPosition(String name, double position) {
        Servo servo = servos.get(name);
        assert servo != null;
        servo.setPosition(position);
    }
    public Servo getServo(String name){
        return servos.get(name);
    }
}
