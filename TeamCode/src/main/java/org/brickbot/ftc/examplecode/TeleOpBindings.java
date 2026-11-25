package org.brickbot.ftc.examplecode;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.brickbot.ftc.examplecode.subsystems.Intake;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.jetbrains.annotations.NotNull;

import brickbot.quickstart.recordautonomous.Bindings;

public class TeleOpBindings extends Bindings {
    RobotHardware robot;

    public TeleOpBindings() {
        robot = RobotHardware.getInstance();
    }

    @Override
    public void update(@NotNull Gamepad gamepad1, @NotNull Gamepad gamepad2) {
        //daca apas un buton atunci se intampla ceva

        if(gamepad1.triangleWasPressed())
        {
            //fa ceva
        }
    }

}
