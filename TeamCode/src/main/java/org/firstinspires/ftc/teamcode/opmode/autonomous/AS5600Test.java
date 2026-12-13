package org.firstinspires.ftc.teamcode.opmode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.AS5600;

@Autonomous(group = "Тесты")
public class AS5600Test extends LinearOpMode {
    public AS5600 encoder;
    public void runOpMode() {
        encoder = hardwareMap.get(AS5600.class, "encodertest");
        telemetry.addLine("hysteresis установлен: " + encoder.setHysteresisVerify(AS5600.AS5600Hysteresis.AS5600_HYSTERESIS_3_LSB));
        telemetry.addLine("slowFilter установлен " + encoder.setSlowFilterVerify(AS5600.AS5600SlowFilter.AS5600_SLOW_FILTER_16X));
        telemetry.addLine("fastFilterThreshold установлен: " + encoder.setFastFilterThresholdVerify(AS5600.AS5600FastFilterThreshold.AS5600_FAST_FILTER_THRESHOLD_SLOW_FILTER_ONLY));
        encoder.setPWMFrequency(AS5600.AS5600PWMFrequency.AS5600_PWM_FREQUENCY_920HZ);

        waitForStart();

        telemetry.addData("угол энкодера", encoder::getDegreesAngle);

        while (opModeIsActive())
            telemetry.update();
    }
}
