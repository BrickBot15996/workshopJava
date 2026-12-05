package org.brickbot.ftc.examplecode;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.brickbot.ftc.examplecode.subsystems.Intake;
import org.brickbot.ftc.examplecode.subsystems.Shooter;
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

        if(gamepad1.square) {
            robot.intake.setIntakeState(Intake.IntakeState.ON);
            robot.intake.setTrackState(Intake.TrackState.ON);
            robot.shooter.setShooterState(Shooter.ShooterState.ON);

        } else if (gamepad1.circle) {
            robot.intake.setIntakeState(Intake.IntakeState.REVERSE);
            robot.intake.setTrackState(Intake.TrackState.REVERSE);

        } else if(gamepad1.triangle){
            robot.shooter.setShooterState(Shooter.ShooterState.OFF);
        }
            else {
            robot.intake.setIntakeState(Intake.IntakeState.OFF);
            robot.intake.setTrackState(Intake.TrackState.OFF);
        }
    }


}
