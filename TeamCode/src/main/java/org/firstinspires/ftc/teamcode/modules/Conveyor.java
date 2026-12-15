package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
public class Conveyor {
    public final DcMotorEx conveyor_motor;
    public static double conveyor_power = 0.4;

    public Conveyor (LinearOpMode opMode, String conveyor_name){
        conveyor_motor = opMode.hardwareMap.get(DcMotorEx.class, conveyor_name);
    }

    /**
     * @return Включен ли конвейер
     */
    public boolean is_on() {return (conveyor_motor.getPower() != 0);}

    /**
     * Включает/выключает конвейер
     */
    public void on_off() {conveyor_motor.setPower(is_on() ? conveyor_power : 0);}
    /**
     * Переключает на обратное вращение конвейер
     */
    public void revers() {conveyor_power = -conveyor_power;}

}
