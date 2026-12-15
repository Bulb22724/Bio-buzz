package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.Cannon;


public class Zaxvat {
    DcMotor capture_motor;
    Cannon cannon;
    public static double capture_power = 0.8;
    public Zaxvat(LinearOpMode opMode, String motor_name) {
        capture_motor = opMode.hardwareMap.get(DcMotor.class, motor_name);
    }

    //включение-выключение заксвата с задержкой после запуска
    public void capture_on_off() {capture_motor.setPower(capture_on() ? capture_power : 0);}
    //возвращает включен ли захват
    public boolean capture_on() {return capture_motor.getPower() != 0;}
    public void revers_capture() {capture_power = -capture_power;}
}
