package org.firstinspires.ftc.teamcode.modules;

import static java.lang.Math.abs;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.VoltageSensor;

@Config
public class Cannon {
    public boolean is_on = false;
    //скорость пушки при 12 вольтах
    public static double VELOCITY_AT_12V = -1500;
    // погрешность в скорости пушки
    public static double DELTA_VELOCITY = 80;
    public final DcMotorEx cannon_motor;
    private final VoltageSensor volt_sensor;
    private final CannonGate linkedGate;
    private static double cannon_power = -1;
    public double sign;
    public static double kP = 0.005;
    public double velocityDif;

    public Cannon(LinearOpMode opMode, String motor_name, CannonGate gate) {
        cannon_motor = opMode.hardwareMap.get(DcMotorEx.class, motor_name);
        volt_sensor = opMode.hardwareMap.voltageSensor.iterator().next();
        linkedGate = gate;
    }

    /**
     * Включает/выключает пушку
     */
    public void on_off() {
        is_on = !is_on;
        cannon_motor.setPower(is_on ? cannon_power : 0);
    }
    /**
     * Переключает на обратное вращение колесо пушки
     */
    public void revers() {cannon_power = 0.4;}
    public void forward_direction() {cannon_power = -1;}


    /**
     * @return Раскручена ли колесо пушки на свою максимальную скорость
     */
    public boolean is_ready() {
        double current_speed = velocity();
        double max_velocity_now = VELOCITY_AT_12V * volt_sensor.getVoltage() / 12;
        return abs(current_speed) >= max_velocity_now - DELTA_VELOCITY;
    }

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

    public void off(){
        cannon_motor.setPower(0);
        is_on = false;
    }
    public void velocityControl(){
        velocityDif = VELOCITY_AT_12V - velocity();
        sign = Math.signum(velocityDif);
        if (Math.abs(velocityDif) > DELTA_VELOCITY){
            cannon_power += kP * sign;
            cannon_power = Math.max(-1, Math.min(1, cannon_power));
        }
        cannon_motor.setPower(cannon_power);
    }
}
