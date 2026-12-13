package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    public Conveyor (LinearOpMode opMode, DcMotorEx conveyorMotor, String conveyor_name){
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }
    public boolean conveyor_on() {
        return (conveyor_motor.getPower() != 0);
    }
    public void on_off_conveyor() {
        conveyor_motor.setPower(conveyor_on()? 1 : 0);
    }
}
