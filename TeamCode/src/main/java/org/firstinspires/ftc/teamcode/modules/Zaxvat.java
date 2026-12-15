package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;


public class Zaxvat {
    public DcMotor capture_motor;
    Cannon cannon;
    public static double capture_power = 0.8;
    public Zaxvat(LinearOpMode opMode, String motor_name) {
        capture_motor = opMode.hardwareMap.get(DcMotor.class, motor_name);
    }

    /**
     * Включает/выключает захват
     */
    public void on_off() {capture_motor.setPower(is_on() ? capture_power : 0);}

    /**
     * @return Включен ли захват
     */
    public boolean is_on() {return capture_motor.getPower() != 0;}

    /**
     * Переключает на обратное вращение захват
     */
    public void revers() {capture_power = -capture_power;}
}
