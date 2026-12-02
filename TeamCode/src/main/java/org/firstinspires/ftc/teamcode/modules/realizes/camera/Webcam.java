package org.firstinspires.ftc.teamcode.modules.realizes.camera;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.hardware.camera.controls.ExposureControl;
import org.firstinspires.ftc.robotcore.external.hardware.camera.controls.GainControl;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.modules.abstractions.Camera;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagGameDatabase;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class Webcam extends Camera {
    WebcamName camera;
    AprilTagProcessor aprilTag;
    VisionPortal visionPortal;
    ExposureControl exposure;
    GainControl gain;
    final double fx = 1447.20666452;
    final double fy = 1445.36496334;
    final double cx = 938.27422;
    final double cy = 596.46596293;
    final Position cameraPosition = new Position(DistanceUnit.INCH,
            0, 0, 0, 0);
    final YawPitchRollAngles cameraOrientation = new YawPitchRollAngles(AngleUnit.DEGREES,
            0, 20, 0, 0);
    @Override
    public void initAprilTag() {
        AprilTagLibrary.Builder aprilTagLibraryBuilder = new AprilTagLibrary.Builder()
                .addTag(21, "TestTag21", 6, DistanceUnit.INCH)
                .addLibrary(AprilTagGameDatabase.getCurrentGameTagLibrary());
        aprilTag = new AprilTagProcessor.Builder()
                .setCameraPose(cameraPosition, cameraOrientation)
                //.setLensIntrinsics(fx, fy, cx, cy)
                .setTagLibrary(aprilTagLibraryBuilder.build())
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();

        builder.setCamera(camera);
        builder.addProcessor(aprilTag);
        builder.enableLiveView(true);
        builder.setStreamFormat(VisionPortal.StreamFormat.YUY2);
        visionPortal = builder.build();
        long deadline = System.currentTimeMillis() + 5000;
        while (System.currentTimeMillis() < deadline && visionPortal.getCameraState() !=
                VisionPortal.CameraState.STREAMING) {
            telemetry.addLine("Camera init...");
            telemetry.update();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        telemetry.clear();
        if (visionPortal.getCameraState() != VisionPortal.CameraState.STREAMING) {
            telemetry.addLine("_Warning!!! Camera uninitilized");
            return;
        }

        exposure = visionPortal.getCameraControl(ExposureControl.class);
        gain = visionPortal.getCameraControl(GainControl.class);

        exposure.setMode(ExposureControl.Mode.Manual);
        exposure.setExposure(1, TimeUnit.MILLISECONDS);
        gain.setGain(255);
    }

    @Override
    public void setProcessor() {
        FtcDashboard.getInstance().startCameraStream(visionPortal, 30);
        visionPortal.setProcessorEnabled(aprilTag, true);
    }

    @Override
    public void stopStream() {
        FtcDashboard.getInstance().stopCameraStream();
        visionPortal.setProcessorEnabled(aprilTag, false);
        visionPortal.close();
    }

    @Override
    public double[] getRawPos() {
        double x = 0, z = 0, y = 0, b = 0, id = 0;
        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        telemetry.addData("# AprilTags Detected", currentDetections.size());
        for (AprilTagDetection detection : currentDetections) {
            if(detection.ftcPose == null) continue;
            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                if((cluster.metadata == null)) continue;

                //if (cluster.metadata.name.contains("Obelisk")) continue;
                x = detection.ftcPose.x;
                z = detection.ftcPose.z;
                y = detection.ftcPose.y;
                b = detection.ftcPose.bearing;

            }else if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                if (single.metadata == null) continue;
                if (single.decisionMargin < 30) continue;

                x = single.ftcPose.x;
                z = single.ftcPose.z;
                y = single.ftcPose.y;
                b = single.ftcPose.bearing;
            }
        }

//        x = -x;
//        b = -b;
        return new double[] {x*1, y*1, z*1, b*1};
    }

    @Override
    public double[] get3DPos() {
        return new double[0];
    }

    @Override
    public void initClasses(HardwareMap hardwareMap, Telemetry telemetry,
                            LinearOpMode L) {
        this.hardwareMap = hardwareMap;
        this.telemetry = telemetry;
        this.L = L;
        this.camera = hardwareMap.get(WebcamName.class, "Webcam 1");
    }
}
