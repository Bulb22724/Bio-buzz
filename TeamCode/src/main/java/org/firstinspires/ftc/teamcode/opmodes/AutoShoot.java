package org.firstinspires.ftc.teamcode.opmodes;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.Cannon;
import org.firstinspires.ftc.teamcode.modules.CannonGate;
import org.firstinspires.ftc.teamcode.modules.Conveyor;
import org.firstinspires.ftc.teamcode.modules.MechTrain;

@Autonomous

public class AutoShoot extends LinearOpMode {
    int target = 100;
    //длина/ширина 1 плитки в мм
    int plate = 610;
    private MechTrain mechTrain;
    private Cannon cannon;
    private CannonGate pollenGate;

    public void runOpMode()  throws InterruptedException{
        mechTrain = new MechTrain(this);
        pollenGate = new CannonGate(this, "pollenGate");
        Conveyor conveyor = new Conveyor(this, "conveyor_motor");
        cannon = new Cannon(this, "cannon_motor", pollenGate);
        waitForStart();
        telemetry.addData("мощность fl", mechTrain.front_left::getPower);
        telemetry.addData("мощность fr", mechTrain.front_right::getPower);
        telemetry.addData("мощность bl", mechTrain.back_left::getPower);
        telemetry.addData("мощность br", mechTrain.back_right::getPower);

        telemetry.addData("положение fl", mechTrain.front_left::getCurrentPosition);
        telemetry.addData("положение fr", mechTrain.front_right::getCurrentPosition);
        telemetry.addData("положение bl", mechTrain.back_left::getCurrentPosition);
        telemetry.addData("положение br", mechTrain.back_right::getCurrentPosition);

        telemetry.addData("погрешность передвижения", MechTrain.delta);

        mechTrain.auto_move_p(plate/2, plate/2, 0);
        cannon.cannon_on_off();
        conveyor.conveyor_on_off();
        sleep(35000);
        cannon.cannon_on_off();
        conveyor.conveyor_on_off();
        mechTrain.auto_move_p(plate/2, 0, 0);
    }
}

