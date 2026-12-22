package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.Zaxvat;

import  org.firstinspires.ftc.teamcode.modules.Cannon;

import org.firstinspires.ftc.teamcode.modules.CannonGate;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Test", group = "LinearOpMode")
public class Test extends LinearOpMode {
    boolean last_g1a = false;
    boolean last_g1x = false;
    boolean last_g1b = false;
    //private CannonGate pollenGate;

    //запуск режима телеопа
    public void runOpMode() throws InterruptedException {
        //MechTrain mechTrain = new MechTrain(this);
        CannonGate pollenGate = new CannonGate(this, "pollenGate");
        Cannon cannon = new Cannon(this, "cannon_motor", pollenGate);
        Zaxvat zaxvat = new Zaxvat(this, "zaxvat_motor");
        waitForStart();


        telemetry.addData("скорость стреляла", cannon::velocity);
        telemetry.addData("мощность на стреляле", cannon.cannon_motor::getPower);
        telemetry.addData("стреляло включено", () -> cannon.is_on);
        telemetry.addData("настройка мощности на пушке", () -> cannon.sign * cannon.kP);
        telemetry.addData("разница целевой и настоящей скорости", () -> cannon.velocityDif);
        telemetry.addData("мощность на захвате", zaxvat.capture_motor::getPower);

        while (opModeIsActive()) {
            //mechTrain.move(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.left_trigger + gamepad1.right_trigger);

            if (cannon.is_on){cannon.velocityControl();}
            //else {cannon.off();}
            if (gamepad1.a && !last_g1a) {cannon.on_off();}

            //if (gamepad1.x && !last_g1x) pollenGate.toggle();

            //pollenGate.servo.setPosition(1 - ((gamepad1.right_stick_y + 1) / 2));

            last_g1a = gamepad1.a;
            last_g1b = gamepad1.b;
            last_g1x = gamepad1.x;


            zaxvat.capture_motor.setPower(gamepad1.right_stick_y);
            if (!cannon.is_on) {
                cannon.cannon_motor.setPower(gamepad1.left_stick_y);
            }

            //cannon.testVelocityAndSetGate(pollenGate);
            telemetry.update();
        }
    }

}
