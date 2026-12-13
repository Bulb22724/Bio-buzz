package org.firstinspires.ftc.teamcode.modules;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;

@Config
public class ColorSensorModule {
    public static int yellowL = 60;
    public static int yellowH = 100;
    public static int redH = 25;
    public static int redL = 245;
    public static int blueL = 210;
    public static int blueH = 260;
    public static double satThreshold = 20.0 / 255.0;
    public static double valThreshold = 25.0 / 255.0;
    public int hue;
    public double sat;
    public double val;

    public ColorSensor sensor;

    public int counterNectar = 0;
    public int counterPollen = 0;
    public  boolean isNectar =  false;
    public boolean isPollen = false;

    public ColorSensorModule(LinearOpMode opMode) {
        sensor = opMode.hardwareMap.get(ColorSensor.class, "color sensor");
    }
    public void update(){
        hue = hue();
        sat = saturation();
        val = value();
        elementsCount();
    }

    /**
     * @return значение hue в HSV, соответствующее цвету, читаемому сенсором в RGB
     */
    public int hue() {

        double r = (double) sensor.red() / 255.0;
        double g = (double) sensor.green() / 255.0;
        double b = (double) sensor.blue() / 255.0;

        double max = Math.max(Math.max(r, g), b);
        double min = Math.min(Math.min(r, g), b);
        double dif = max - min;
        int h;

        if (min == max) {
            h = -1;
        } else if (r == max && g >= b) {
            h = (int) (60.0 * (g - b) / dif);
        } else if (r == max && g < b) {
            h = (int) (60.0 * (g - b) / dif) + 360;
        } else if (g == max) {
            h = (int) (60.0 * (b - r) / dif) + 120;
        } else {
            h = (int) (60.0 * (r - g) / dif) + 240;
        }

        return h;
    }


    public double saturation(){

        double r = (double) sensor.red() / 255.0;
        double g = (double) sensor.green() / 255.0;
        double b = (double) sensor.blue() / 255.0;

        double max = Math.max(Math.max(r, g), b);
        double min = Math.min(Math.min(r, g), b);
        double s;

        if (max == 0){
            s = 0;
        }
        else {
            s = min/max;
        }
        return s;
    }

    public double value(){
        double r = (double) sensor.red() / 255.0;
        double g = (double) sensor.green() / 255.0;
        double b = (double) sensor.blue() / 255.0;

        double v = Math.max(Math.max(r, g), b);
        return v;
    }


    /**
     * @return Цвет игрового элемента (жёлтый, синий, красный, никакой)
     */
    public String colorRead() {
        if (yellowL <= hue && hue <= yellowH && sat > satThreshold && val > valThreshold) {
            return "yellow";
        } else if (hue >= 0 && (hue <= redH || redL <= hue) && sat > satThreshold && val > valThreshold) {
            return "red";
        } else if (blueL <= hue && hue <= blueH && sat > satThreshold && val > valThreshold) {
            return "blue";
        } else {
            return "none";
        }

    }

    public void elementsCount(){
        switch (colorRead()){
            case "red":
            case "blue":
                if (!isNectar){
                    counterNectar += 1;
                }
                isNectar = true;
                break;
            case "yellow":
                if (!isPollen){
                    counterPollen += 1;
                }
                isPollen = true;
                break;
            case "none":
                isNectar = false;
                isPollen = false;
                break;
        }
    }


}
