package org.firstinspires.ftc.teamcode.opmode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.modules.AprilTagWebcam;

@Autonomous(group = "Тесты")
public class AprilTagTest extends LinearOpMode {
    public void runOpMode() {
        AprilTagWebcam webcam = new AprilTagWebcam(this);

        waitForStart();

        while (opModeIsActive()) {
            webcam.detect();
            telemetry.update();
        }

        webcam.end();
    }
}
