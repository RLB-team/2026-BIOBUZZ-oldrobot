package org.firstinspires.ftc.teamcode.TeleOp

import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.OuttakeConsts.SHOOT_RPM
import org.firstinspires.ftc.vision.VisionPortal

class Debug(val telemetry: Telemetry)
{
   @JvmOverloads
   fun print(outtakeVelocity: Double, intakeWebcam: VisionPortal,
             loopTimeHz: Double = 0.0, intakeCurrent: Double = 0.0)
   {
      telemetry.addLine("Outtake = $outtakeVelocity / $SHOOT_RPM RPM")
      telemetry.addData("Intake Current (AMPS)", intakeCurrent)
      telemetry.addData("Loop Time (HZ)", loopTimeHz)
      telemetry.addData("Outtake", outtakeVelocity)
      telemetry.addData("Camera Status", intakeWebcam.cameraState)
      telemetry.update()
   }
}