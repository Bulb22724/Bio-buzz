package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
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
