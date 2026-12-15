package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    private boolean enabled = false;
    public Conveyor (LinearOpMode opMode, String conveyor_name){
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }
    public boolean conveyorOn() {
        return enabled;
    }
    public void toggle() {
        setState(!enabled);
    }

    public void setState(boolean newState) {
        conveyor_motor.setPower(newState ? -1 : 0);
        enabled = newState;
    }

    public boolean getState() {
        return enabled;
    }
}
