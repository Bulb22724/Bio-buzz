package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.modules.Zaxvat;
import org.firstinspires.ftc.teamcode.modules.Cannon;
import org.firstinspires.ftc.teamcode.modules.CannonGate;
import org.firstinspires.ftc.teamcode.modules.Conveyor;
import org.firstinspires.ftc.teamcode.modules.MechTrain;

import java.util.concurrent.TimeUnit;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp", group = "LinearOpMode")
@Config
public class TeleOp extends LinearOpMode {
    public double retractDurationSeconds = 0.5;
    boolean last_g1a = false;
    boolean last_g1x = false;
    boolean last_g1b = false;
    private CannonGate pollenGate;
    //    double retractTime = 1;

    //запуск режима телеопа
    public void runOpMode() throws InterruptedException {
        MechTrain mechTrain = new MechTrain(this);
        pollenGate = new CannonGate(this, "pollenGate");
        Cannon cannon = new Cannon(this, "cannon_motor", pollenGate);
        Zaxvat zaxvat = new Zaxvat(this, "zaxvat_motor");
        Conveyor conveyor = new Conveyor(this, "conveyorMotor");
        ElapsedTime timer = new ElapsedTime();

        waitForStart();

        pollenGate.setExtended(true);
//        ElapsedTime retractTimer = new ElapsedTime();

        telemetry.addData("стреляло по идее включено", () -> cannon.is_on);
        telemetry.addData("мощность на стреляле", cannon.cannon_motor::getPower);
        telemetry.addData("захват включен", () -> zaxvat.is_on);

        while (opModeIsActive()) {

            telemetry.addLine("Управление ездой на левый стик");
            telemetry.addLine("управление конвеером на крестовину");
            telemetry.addLine("a включает и вторым нажатием выключает пушку и подаёт мячи");
            telemetry.addLine("b включает и вторым нажатием выключает захват");
            telemetry.addLine("x останавливает всё");
            telemetry.addLine("");
            //telemetry.addData("заслонка пыльцы закрыта", pollenGate::getCurrentlyExtended);
            //telemetry.addData("состояние заслонки пыльцы", pollenGate.servo::getPosition);

            mechTrain.move(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.left_trigger - gamepad1.right_trigger);

            if (gamepad1.a && !last_g1a) {
                cannon.on_off();
                conveyor.on_off();
            }
            //включает захват и конвейер, переключает пушку на обратное вращение для отталкивания мячей
            if (gamepad1.b && !last_g1b) {
                zaxvat.on_off();
                cannon.revers(); //в случае появления заслонки удалить эту и следущую строку
                cannon.on_off();
                if (conveyor.is_on()) {
                    conveyor.revers();
                    while (opModeIsActive() & timer.milliseconds() < 50) {
                        mechTrain.move(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.left_trigger - gamepad1.right_trigger);
                    }
                }

                conveyor.on_off();

            }
                // тут задумка такова: предлагают перед началом стрельбы временно
                // включить конвеер и стрельбу в обратном направлении, чтобы
                // оттащить ИЭ от пушки (стоя там, он плохо летит).
                // возможно дело в проводке или конфиге (но скорее в логике), но
                // мы не смогли сделать так, чтобы это нормально работало.
                // TODO: доделать.
//                if (!zaxvat.is_on) {
//                    retractTimer.reset();
//                    conveyor.revers();
//                    cannon.cannon_revers();
//                }
//            }
//            if ((retractTimer.seconds() >= retractTime) && (!zaxvat.is_on)){
//                zaxvat.capture_motor.setPower(0);
//            }

            if (gamepad1.x && !last_g1x) {
                zaxvat.off();
                cannon.off();
                conveyor.off();
            }
//                pollenGate.toggle();

            last_g1a = gamepad1.a;
            last_g1b = gamepad1.b;
            last_g1x = gamepad1.x;

            /*if (retractTimer != null
                    && retractTimer.time(TimeUnit.SECONDS) > retractDurationSeconds) {
                retractTimer = null;
                conveyor.revers();
                cannon.cannon_revers();
            }*/

//            cannon.testVelocityAndSetGate();

            if (gamepad1.dpad_up){
                conveyor.conveyor_motor.setPower(conveyor.conveyor_power);
            }
            if (gamepad1.dpad_down){
                conveyor.conveyor_motor.setPower(-conveyor.conveyor_power);
            }
            if (!gamepad1.dpad_up && !gamepad1.dpad_down){
                conveyor.conveyor_motor.setPower(0);
            }

            telemetry.update();
        }
    }
}
