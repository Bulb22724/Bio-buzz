package org.firstinspires.ftc.teamcode.modules;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Config
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    public static double conveyor_power = -1;

    public static boolean is_on = false;

    public Conveyor(LinearOpMode opMode, String conveyor_name) {
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }


    /**
     * Включает/выключает конвейер
     */
    public void on_off() {
        conveyor_motor.setPower(!is_on ? conveyor_power : 0);
        is_on = !is_on;
    }

    /**
     * Переключает на обратное вращение конвейер
     */
    public void revers() {
        conveyor_power = -conveyor_power;
    }

    public void off(){
        conveyor_motor.setPower(0);
        is_on = false;
    }

}
