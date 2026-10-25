package org.brickbot.ftc.examplecode.subsystems;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.brickbot.ftc.examplecode.RobotHardware;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.jetbrains.annotations.NotNull;
import org.brickbot.ftc.examplecode.Constants;
import brickbot.quickstart.controlalgorithms.PDFSController;
import brickbot.quickstart.devices.BrickMotor;
import brickbot.quickstart.devices.HubManager;
import brickbot.quickstart.subsystems.Subsystem;

public class MecanumDrive extends Subsystem {
    private RobotHardware robot;

    //public BrickMotor frontLeft; //decalram motoare
    //public BrickMotor frontRight;
    //public BrickMotor rearLeft;
    //public BrickMotor rearRight;
    //private double x, xRot;  folosite pt a caluclare
//    private double y, yRot;
   // private double frontLeftPower, rearLeftPower, frontRightPower, rearRightPower;

//    public MecanumDrive() {
//        frontLeft = new BrickMotor("frontLeft");
//        frontRight = new BrickMotor("frontRight");
//        rearLeft = new BrickMotor("rearLeft");
//        rearRight = new BrickMotor("rearRight");
//
//    }

//    public enum SteeringBindings {
//        RIGHT_STICK,
//        TRIGGERS
//    }
//
//    private SteeringBindings steeringBindings = SteeringBindings.RIGHT_STICK;
//    private DcMotor.ZeroPowerBehavior zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE;

    @Override
    public void init(@NotNull HardwareMap hwMap) {
        robot = RobotHardware.getInstance();

//        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        rearLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        rearRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//
//        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
//        rearLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        rearRight.setDirection(DcMotorSimple.Direction.FORWARD);
//
//        frontLeft.setZeroPowerBehavior(zeroPowerBehavior);
//        frontRight.setZeroPowerBehavior(zeroPowerBehavior);
//        rearLeft.setZeroPowerBehavior(zeroPowerBehavior);
//        rearRight.setZeroPowerBehavior(zeroPowerBehavior);
    }

    @Override
    public void read() {
//        y = robot.gamepad1.left_stick_y; //-
//        x = robot.gamepad1.left_stick_x;
//        xRot = robot.gamepad1.right_stick_x;
    }

    @Override
    public void compute() {

//        frontLeftPower = y + x + xRot;
//        rearLeftPower  = y - x + xRot;
//        frontRightPower= y - x + xRot;
//        rearRightPower = y + x - xRot;

    }

    @Override
    public void write() {
//        frontLeft.setPower(frontLeftPower);
//        rearLeft.setPower(rearLeftPower);
//        rearRight.setPower(rearRightPower);
//        frontRight.setPower(frontRightPower);
    }

//    public MecanumDrive setSteeringBindings(SteeringBindings steeringBindings) {
//        this.steeringBindings = steeringBindings;
//        return this;
//    }


//    public MecanumDrive setZeroPowerBehavior(DcMotor.ZeroPowerBehavior zeroPowerBehavior) {
//        this.zeroPowerBehavior = zeroPowerBehavior;
//        return this;
//    }
}