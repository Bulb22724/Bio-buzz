package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    public static double conveyor_power = 0.4;

    public Conveyor (LinearOpMode opMode, String conveyor_name){
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }
    public boolean conveyor_on() {return (conveyor_motor.getPower() != 0);}
    public void conveyor_on_off() {conveyor_motor.setPower(conveyor_on() ? conveyor_power : 0);}
    public void revers_conveyor() {conveyor_power = -conveyor_power;}

}
