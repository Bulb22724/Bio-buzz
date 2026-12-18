package org.firstinspires.ftc.teamcode.modules;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Config

public class Zaxvat {
    public DcMotor capture_motor;
    Cannon cannon;


    public static double capture_power = 0.65;

    public boolean is_on;
    public Zaxvat(LinearOpMode opMode, String motor_name) {
        capture_motor = opMode.hardwareMap.get(DcMotor.class, motor_name);
    }

    /**
     * Включает/выключает захват
     */
    public void on_off() {
        capture_motor.setPower(!is_on ? capture_power : 0);
        is_on = !is_on;
    }

    /**
     * Переключает на обратное вращение захват
     */
    public void revers() {capture_power = -capture_power;}

    public void off() {
        capture_motor.setPower(0);
        is_on = false;
    }

}
