package org.firstinspires.ftc.teamcode.modules;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

/**
 *  Заслонка стрельбы
 */
public class CannonGate {
    public static final double EXTENDED_SERVO_POSITION = 0.5;
    public static final double COLLAPSED_SERVO_POSITION = 0.8;
    public final Servo servo;

    private boolean currentlyExtended;

    /**
     * Создать новую заслонку, останавливающую игровые элементы по пути к
     * механизму стрельбы.
     * @param opMode (LinearOpMode) - opMode, к которому привязана заслонка
     * @param servoName (String) - название сервопривода в hardwareMap, при
     *                  помощи которого приводится в движение заслонка.
     */
    public CannonGate(LinearOpMode opMode, String servoName) {
        this(opMode.hardwareMap.get(Servo.class, servoName));
    }

    /**
     * Создать новую заслонку, останавлювающую игровые элементы по пути к
     * механизму стрельбы
     * @param servo (Servo) - сервопривод, при помощи которого приводится в
     *              движение заслонка.
     */
    public CannonGate(Servo servo) {
        this.servo = servo;
    }

    /**
     * Установить состояние закрытости заслонки.
     * @param extended (boolean) - должна ли заслонка закрыться.
     */
    public void setExtended(boolean extended) {
        servo.setPosition(extended ? EXTENDED_SERVO_POSITION : COLLAPSED_SERVO_POSITION);
        currentlyExtended = extended;
    }

    /**
     * @return (boolean) - состояние закрытости заслонки.
     */
    public boolean getCurrentlyExtended() {
        return currentlyExtended;
    }

    /**
     * Установить состояние закрытости, обратное установленному на данный момент.
     */
    public void toggle() {
        setExtended(!getCurrentlyExtended());
    }
}
