package org.brickbot.ftc.examplecode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.brickbot.ftc.examplecode.RobotHardware;
import org.jetbrains.annotations.NotNull;

import brickbot.quickstart.devices.BrickMotor;
import brickbot.quickstart.subsystems.Subsystem;

public class Shooter extends Subsystem {
    private RobotHardware robot;
    private BrickMotor shooter_1;
    private BrickMotor shooter_2;

    public Shooter() {
        shooter_1 = new BrickMotor("shooter_1");
        //shooter_2 = new BrickMotor("shooter_2");
    }

    public enum ShooterState {
        ON(1.0),
        OFF(0.0),
        REVERSE(-1.0);
        private final double power;

        public double getPower() {
            return power;
        }

        ShooterState(double power) {
            this.power = power;
        }
    }

    private ShooterState state = ShooterState.OFF;


    @Override
    public void init(@NotNull HardwareMap hwMap) {
        robot = RobotHardware.getInstance();
        System.out.println("shooter init");
    }

    @Override
    public void read() {

    }

    @Override
    public void compute() {
    }

    @Override
    public void write() {
        shooter_1.setPower(state.getPower());
        //shooter_2.setPower(state.getPower());
    }

    public void setShooterState(ShooterState state) {
        this.state = state;
    }
    public double getPower()
        {
           return shooter_1.getPower();
        }
}