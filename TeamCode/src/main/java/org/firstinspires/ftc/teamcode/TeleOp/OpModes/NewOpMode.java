package org.firstinspires.ftc.teamcode.TeleOp.OpModes;

import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.DriveConsts.DRIVE_TURN_BIAS;
import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.DriveConsts.DRIVE_X_BIAS;
import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.DriveConsts.DRIVE_Y_BIAS;
import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.OuttakeConsts.SHOOT_RPM;
import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.RuntimeConsts.RUN_TELEMETRY;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.TeleOp.RobotConfig;
import org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.TransferConsts.transferStates;

@TeleOp(name="New OpMode (for outtake testing)")
public final class NewOpMode extends RobotConfig
{
   @Override
   public void runOpMode()
   {
      initRobot();

      final var timer = new ElapsedTime();

      var transferState = transferStates.IDLE;

      waitForStart();

      while (opModeIsActive()) {
         clearBulkCache();

         final double loopTimeMilliseconds = timer.milliseconds();
         timer.reset();

         double loopTimeHz;
         if (loopTimeMilliseconds != 0) {
            loopTimeHz = 1000 / loopTimeMilliseconds;
         } else {
            loopTimeHz = 0;
         }

         final double outtakeVelocity = -outtake.getVelocity();
         final double intakeCurrent   = intaker.motorEx.getCurrent(CurrentUnit.AMPS);

         final double driveX  = gamepad1.left_stick_x  * DRIVE_X_BIAS;
         final double driveY  = gamepad1.left_stick_y  * DRIVE_Y_BIAS;
         final double driveRx = gamepad1.right_stick_x * DRIVE_TURN_BIAS;

         // --- Drive ---
         Drive.driveRobotCentric(driveX, driveY, driveRx);

         // --- Intake / Index ---
         if (gamepad1.a) {
            Transfer.intake();
         } else if (gamepad1.y) {
            Transfer.eject();
         } else if (gamepad1.b) {
            Transfer.feed();
         } else if (gamepad1.x) {
            Transfer.purge();
         } else if (transferState != transferStates.SHOOTING) {
            Transfer.stop();
         }

         // --- Outtake ---
         if (gamepad1.left_trigger != 0) {
            Outtake.runDouble(SHOOT_RPM);
            transferState = transferStates.SHOOTING;
         } else {
            Outtake.stopDouble();
            transferState = transferStates.IDLE;
         }
         Outtake.indexIfFlywheelReady(outtakeVelocity);

         // --- Telemetry and Logging ---
         if (RUN_TELEMETRY) {
            Debug.print(outtakeVelocity, intakeWebcam, loopTimeHz, intakeCurrent);
         }
      }
   }
}