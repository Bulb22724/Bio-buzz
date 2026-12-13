package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    public Conveyor (LinearOpMode opMode, String conveyor_name){
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }
    public boolean conveyorOn() {
        return (conveyor_motor.getPower() != 0);
    }
    public void toggle() {
        conveyor_motor.setPower(conveyorOn() ? 1 : 0);
    }
}
