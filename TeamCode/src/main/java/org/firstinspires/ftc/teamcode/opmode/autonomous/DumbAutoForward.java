package org.firstinspires.ftc.teamcode.opmode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.MechTrain;

@Autonomous
public class DumbAutoForward extends LinearOpMode {
    public MechTrain mechTrain;
    public void runOpMode() {
        mechTrain = new MechTrain(this);

        waitForStart();

        mechTrain.move(0, 1, 0);
        sleep(300);
        mechTrain.move(0, 0, 0);
    }
}
