package org.brickbot.ftc.examplecode.teleop;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.brickbot.ftc.examplecode.RobotHardware;
import org.brickbot.ftc.examplecode.TeleOpBindings;

import brickbot.quickstart.opmode.BrickOpMode;

@TeleOp(name = "TeleOpExample", group = "Examples")
@brickbot.quickstart.opmode.annotations.Robot(robot = RobotHardware.class)
//!!!
@brickbot.quickstart.opmode.annotations.Bindings(bindings = TeleOpBindings.class)
public class TeleOpExample extends BrickOpMode {
    @Override
    public void onInit() {
        System.out.println("Passed gamepads to robot.");

        RobotHardware.getInstance().gamepad1 = gamepad1;
        RobotHardware.getInstance().gamepad2 = gamepad2;
        RobotHardware.getInstance().init();

        getHubManager().disableExpansionHubCaching();
    }

    @Override
    public void initLoop() {

    }

    @Override
    public void onStart() {

    }

    @Override
    public void run() {
            telemetry.addData("cross is pressed" , gamepad1.cross);
            telemetry.addData("cross  was pressed" , gamepad1.crossWasPressed());
            telemetry.addData("left trigger" , gamepad1.left_trigger);
            telemetry.addData("shoer power" , RobotHardware.getInstance().shooter.getPower());
    }

}



