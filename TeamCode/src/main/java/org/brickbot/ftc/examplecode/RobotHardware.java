package org.brickbot.ftc.examplecode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.brickbot.ftc.examplecode.subsystems.Intake;
import org.brickbot.ftc.examplecode.subsystems.MecanumDrive;
import org.brickbot.ftc.examplecode.subsystems.Shooter;
import org.brickbot.ftc.examplecode.subsystems.Turret;

import brickbot.quickstart.subsystems.Robot;

public class RobotHardware extends Robot {
    private static final RobotHardware INSTANCE = new RobotHardware();

    public Intake intake;
    public Turret turret;
    //public MecanumDrive mecanumDrive;
    public Shooter shooter;
    public Gamepad gamepad1;
    public Gamepad gamepad2;

    private RobotHardware() {
        //se declara subsystems
        turret = new Turret();
        intake = new Intake();
        shooter = new Shooter();
    }

    public static RobotHardware getInstance() {
        return INSTANCE;
    }
    @Override
    public void init() {
        System.out.println("Init robot");
    }

    @Override
    public void autonomousInit() {

    }

    @Override
    public void teleOpInit() {

    }

    @Override
    public void update() {

    }
}
