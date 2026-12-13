package org.firstinspires.ftc.teamcode.opmode.remote;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.modules.MechTrain;

@TeleOp(group = "Тесты")
public class EncoderDisplay extends LinearOpMode {
    public MechTrain mechTrain;

    @Override
    public void runOpMode() {
        mechTrain = new MechTrain(this);

        telemetry.addData("front_left", mechTrain.front_left::getCurrentPosition);
        telemetry.addData("front_right", mechTrain.front_right::getCurrentPosition);
        telemetry.addData("back_left", mechTrain.back_left::getCurrentPosition);
        telemetry.addData("back_right", mechTrain.back_right::getCurrentPosition);

        waitForStart();

        while (opModeIsActive())
            telemetry.update();
    }
}
