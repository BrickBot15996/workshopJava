package org.brickbot.ftc.examplecode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.brickbot.ftc.examplecode.RobotHardware;
import org.jetbrains.annotations.NotNull;

import brickbot.quickstart.subsystems.Subsystem;

public class SubsystemExample extends Subsystem {

//    private final BrickMotor motor = new BrickMotor("MotorExample");
//    private final BrickServo servo = new BrickServo("ServoExample");
//    private final BrickCRServo crServo = new BrickCRServo("CRServoExample");
//    private final BrickEncoder encoder = new BrickEncoder("EncoderExample");
    private RobotHardware robot;

    @Override
    public void init(@NotNull HardwareMap hwMap) {
        robot = RobotHardware.getInstance();
    }

    @Override
    public void read() {
        //one subsystem
    }

    @Override
    public void compute() {

    }

    @Override
    public void write() {

    }
}
