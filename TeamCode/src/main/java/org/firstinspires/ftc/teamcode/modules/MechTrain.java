package org.firstinspires.ftc.teamcode.modules;

import static java.lang.Math.PI;
import static java.lang.Math.abs;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.util.List;

@Config
public class MechTrain {
    public static final double KB_GEAR_RATIO = 32.0 / 18.0;
    public static final double ENCODER_TICKS_PER_REVOLUTION = 751.8347107438016 * KB_GEAR_RATIO;
    public static final int WHEEL_DIAMETER_MM = 96;
    LinearOpMode opMode;
    public DcMotor front_left;
    public DcMotor front_right;
    public DcMotor back_left;
    public DcMotor back_right;
    // ошибки к каждому мотору по их сокращенным названиям
    // максимальная погрешность, при которой продолжается автоматическое движение
    public static double delta = 10;
    public static double kp = 500;

    public MechTrain(LinearOpMode opMode) {
        front_left = opMode.hardwareMap.get(DcMotor.class, "front_left");
        front_right = opMode.hardwareMap.get(DcMotor.class, "front_right");
        back_left = opMode.hardwareMap.get(DcMotor.class, "back_left");
        back_right = opMode.hardwareMap.get(DcMotor.class, "back_right");

        front_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        front_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        back_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        back_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        this.opMode = opMode;
    }

    /**
     * Подача мощности на моторы для перемещения по осям
     *
     * @param x мощность по оси x
     * @param y сощность по оси y
     * @param rt мощность для поворота робота
     */
    public void move(double x, double y, double rt) {
        front_left.setPower(y - x + rt);
        front_right.setPower(-(y + x - rt));
        back_left.setPower(y + x + rt);
        back_right.setPower(-(y - x - rt));
    }

    /**
     * Метод преобразования тиков мотора в мм пройденные
     */
    public double ticksToMm(int ticks){
        return ticks * (WHEEL_DIAMETER_MM * PI / ENCODER_TICKS_PER_REVOLUTION);
    }

    /**
     * Метод преобразования мм пройденные в тики мотора
     */
    public int mmToTicks(double mm) {
        return (int) (mm * (ENCODER_TICKS_PER_REVOLUTION / (WHEEL_DIAMETER_MM * PI)));
    }

    /**
     * Метод преобразования градусов в тики мотора
     */
    public  int anglesToTicks(double angle) {
        return (mmToTicks((angle * PI * 32.314)/180));
    }
    /**
     * Метод, который устанавливает режим для всех моторов КБ
     * @param mode - режим вращения
     */
    public void allSetMode(DcMotor.RunMode mode) {
        front_left.setMode(mode);
        front_right.setMode(mode);
        back_left.setMode(mode);
        back_right.setMode(mode);
    }

    /**
     * @param tx растояние которое должен проехать робот по оси x
     * @param ty растояние которое должен проехать робот по оси x
     * @param tr растояние которое должен проехать робот по оси x
     * @return Возвращает коэфициент p [переднего левого мотора, переднего правого мотора, заднего левого, заднего правого]
     */
    public List<Double> calc_e(int tx, int ty, int tr){
        //рассчитывает ошибки для каждого мотора по оси x
        double ex_f_l = tx + front_left.getCurrentPosition();
        double ex_f_r = tx + front_right.getCurrentPosition();
        double ex_b_l = tx - back_left.getCurrentPosition();
        double ex_b_r = tx - back_right.getCurrentPosition();
        //рассчитывает ошибки для каждого мотора по оси y
        double ey_f_l = ty - front_left.getCurrentPosition();
        double ey_f_r = ty + front_right.getCurrentPosition();
        double ey_b_l = ty - back_left.getCurrentPosition();
        double ey_b_r = ty + back_right.getCurrentPosition();
        //рассчитывает ошибки для каждого мотора для поворота робота
        double er_f_l = tr - front_left.getCurrentPosition();
        double er_f_r = tr - front_right.getCurrentPosition();
        double er_b_l = tr - back_left.getCurrentPosition();
        double er_b_r = tr - back_right.getCurrentPosition();
        //рассчитывает ошибки для каждого мотора
        double efull_f_l = ey_f_l - ex_f_l + er_f_l;
        double efull_f_r = -ey_f_r - ex_f_r + er_f_r;
        double efull_b_l = ey_b_l + ex_b_l + er_b_l;
        double efull_b_r = -ey_b_r + ex_b_r + er_b_r;

        return List.of(efull_f_l, efull_f_r, efull_b_l, efull_b_r);
    }

    /**
     * Проезжает при помощи p регулятора заданное расстояние
     *
     * @param tx - расстояние в мм по x
     * @param ty - расстояние в мм по y
     * @param tr - поворот робота в градусах
     */
    public void auto_move_p(double tx, double ty, double tr) {
        int target_y = mmToTicks(ty);
        int target_x = mmToTicks(tx);
        int target_r = anglesToTicks(tr);

        allSetMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        allSetMode(DcMotor.RunMode.RUN_USING_ENCODER);

        List<Double> list_e = calc_e(target_x, target_y, target_r);

        double e_f_l = list_e.get(0);
        double e_f_r = list_e.get(1);
        double e_b_l = list_e.get(2);
        double e_b_r = list_e.get(3);

        while (opMode.opModeIsActive() &&
                (abs(e_f_l) > delta) ||
                (abs(e_f_r) > delta) ||
                (abs(e_b_l) > delta) ||
                (abs(e_b_r) > delta)) {

            list_e = calc_e(target_x, target_y, target_r);

            e_f_l = list_e.get(0);
            e_f_r = list_e.get(1);
            e_b_l = list_e.get(2);
            e_b_r = list_e.get(3);

            front_left.setPower(e_f_l / kp);
            front_right.setPower(e_f_r / kp);
            back_left.setPower(e_b_l / kp);
            back_right.setPower(e_b_r / kp);

            opMode.telemetry.addData("ошибка переднего левого", e_f_l);
            opMode.telemetry.addData("ошибка переднего правого", e_f_r);
            opMode.telemetry.addData("ошибка заднего левого", e_b_l);
            opMode.telemetry.addData("ошибка заднего правого", e_b_r);

            opMode.telemetry.update();
        }
        move(0, 0, 0);

    }


}
