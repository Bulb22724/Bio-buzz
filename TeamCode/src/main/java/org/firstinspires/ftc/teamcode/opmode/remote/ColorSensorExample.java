package org.firstinspires.ftc.teamcode.opmode.remote;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.modules.ColorSensorModule;

@TeleOp(group = "Тесты")
@Config
public class ColorSensorExample extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        //
        ColorSensorModule colorSensor = new ColorSensorModule(this);
        waitForStart();

        while (opModeIsActive()){
            colorSensor.update();
            telemetry.addData("game element is", colorSensor.colorRead());
            telemetry.addData("red", colorSensor.sensor.red());
            telemetry.addData("green", colorSensor.sensor.green());
            telemetry.addData("blue", colorSensor.sensor.blue());
            telemetry.addData("hue in HSV", colorSensor.hue);
            telemetry.addData("saturation in HSV", colorSensor.sat);
            telemetry.addData("value in HSV", colorSensor.val);
            telemetry.addData("count of pollen", colorSensor.counterPollen);
            telemetry.addData("count of nectar", colorSensor.counterNectar);
            telemetry.addData("is there nectar", colorSensor.isNectar);
            telemetry.addData("is there pollen", colorSensor.isPollen);
            telemetry.update();
        }
    }
}
