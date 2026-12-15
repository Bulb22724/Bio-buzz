package org.firstinspires.ftc.teamcode.modules;

import static java.lang.Math.abs;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.VoltageSensor;

@Config
public class Cannon {
    private boolean cannon_on = false;
    //скорость пушки при 12 вольтах
    public static final double VELOCITY_AT_12V = 1800;
    // погрешность в скорости пушки
    public static final double DELTA_VELOCITY = 40;
    public final DcMotorEx cannon_motor;
    private final VoltageSensor volt_sensor;
    private final CannonGate linkedGate;
    private static double cannon_power = 0.8;

    public Cannon(LinearOpMode opMode, String motor_name, CannonGate gate) {
        cannon_motor = opMode.hardwareMap.get(DcMotorEx.class, motor_name);
        volt_sensor = opMode.hardwareMap.voltageSensor.iterator().next();
        linkedGate = gate;
    }

    /**
     * Включает/выключает пушку
     */
    public void on_off() {
        cannon_on = !cannon_on;
        cannon_motor.setPower(cannon_on ? cannon_power : 0);
    }
    /**
     * Переключает на обратное вращение колесо пушки
     */
    public void cannon_revers() {cannon_power = 0.6 - cannon_power;}

    /**
     * @return Раскручена ли колесо пушки на свою максимальную скорость
     */
    public boolean is_ready() {
        double current_speed = velocity();
        double max_velocity_now = VELOCITY_AT_12V * volt_sensor.getVoltage() / 12;
        return abs(current_speed) >= max_velocity_now - DELTA_VELOCITY;
    }

    /**
     * @return включена ли пушка
     */
    public boolean is_on() {return cannon_on;}

    /**
     * @return скорость пушки в данный момент
     */
    public double velocity() {return cannon_motor.getVelocity();}

    /**
     * Проверить, является ли скорость мотора стрельбы достаточной
     * для выстрела и установить состояние заслонки соответственно.
     */
    public void testVelocityAndSetGate() {
        /*
            Пушка готова    Пушка включена    Заслонка закрыта
            да              да                нет
            нет             да                да
            нет             нет               да
         */
        //linkedGate.setExtended(!(cannon_on && is_cannon_ready()));
    }
}
