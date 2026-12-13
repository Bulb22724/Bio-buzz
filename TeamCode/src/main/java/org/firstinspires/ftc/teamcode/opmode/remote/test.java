package org.firstinspires.ftc.teamcode.opmode.remote;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.Cannon;
import org.firstinspires.ftc.teamcode.modules.CannonGate;
import org.firstinspires.ftc.teamcode.modules.Conveyor;
import org.firstinspires.ftc.teamcode.modules.MechTrain;
import org.firstinspires.ftc.teamcode.modules.Zaxvat;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Test", group = "Тесты")
public class test extends LinearOpMode {
    boolean last_g1a = false;
    boolean last_g1x = false;
    boolean last_g1b = false;
    boolean last_g1y = false;
    private CannonGate pollenGate;
    private Conveyor pollenConveyor;

    //запуск режима телеопа
    public void runOpMode() throws InterruptedException {
        MechTrain mechTrain = new MechTrain(this);
        pollenGate = new CannonGate(this, "pollenGate");
        Cannon cannon = new Cannon(this, "cannon_motor", pollenGate);
        Zaxvat zaxvat = new Zaxvat(this, "zaxvat_motor");
        pollenConveyor = new Conveyor(this);
        waitForStart();

        telemetry.addData("Положение заслонки", pollenGate.servo::getPosition);
        telemetry.addData("Скорость пушки", cannon::velocity_cannon);
        telemetry.addData("Достаточно для стрельбы", cannon::is_cannon_ready);
        telemetry.addData("Состояние конвеера пыльцы", () -> pollenConveyor.isEnabled() ? (pollenConveyor.isGoingBackwards() ? "вращается назад" : "вращается вперёд") : "выключен");

        while (opModeIsActive()) {
            mechTrain.move(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.left_trigger + gamepad1.right_trigger);

            if (gamepad1.a && !last_g1a) {cannon.cannon_on_off();}

            if (gamepad1.b && !last_g1b) {zaxvat.capture();}

            if (gamepad1.x && !last_g1x) pollenGate.toggle();

            if (gamepad1.y && !last_g1y) pollenConveyor.togglePower();

            //pollenGate.servo.setPosition(1 - ((gamepad1.right_stick_y + 1) / 2));

            last_g1a = gamepad1.a;
            last_g1b = gamepad1.b;
            last_g1x = gamepad1.x;
            last_g1y = gamepad1.y;

            //cannon.testVelocityAndSetGate(pollenGate);
            telemetry.update();
        }
    }

}
