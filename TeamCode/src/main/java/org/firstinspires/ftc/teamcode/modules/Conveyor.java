package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Conveyor {
    public DcMotor pushingMotor;
    public static final double PUSH_VELOCITY = 0.5;

    private boolean enabled;
    private boolean goingBackwards;
    public Conveyor(LinearOpMode opMode) {
        pushingMotor = opMode.hardwareMap.get(DcMotor.class, "pollen_conveyor");
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isGoingBackwards() {
        return goingBackwards;
    }

    public void setEnabled(boolean newState) {
        this.enabled = newState;
    }

    public void setReversed(boolean newState) {
        this.goingBackwards = newState;
    }

    public void togglePower() {
        setEnabled(!enabled);
    }

    public void toggleDirection() {
        setReversed(!goingBackwards);
    }
}
