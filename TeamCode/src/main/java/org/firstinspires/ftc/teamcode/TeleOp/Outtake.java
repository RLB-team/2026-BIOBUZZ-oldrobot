package org.firstinspires.ftc.teamcode.TeleOp;

import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.OuttakeConsts.*;
import static org.firstinspires.ftc.teamcode.TeleOp.SubsystemConsts.TransferConsts.*;

import com.arcrobotics.ftclib.hardware.ServoEx;
import com.arcrobotics.ftclib.hardware.motors.MotorEx;

public final class Outtake
{
   private final MotorEx innerOuttake, outtake, indexer, intaker;
   private final ServoEx indexerGate;

   public Outtake(final MotorEx innerOuttake, final MotorEx outtake, final MotorEx indexer,
                  final MotorEx intaker, final ServoEx indexerGate)
   {
      this.outtake = outtake;
      this.innerOuttake = innerOuttake;
      this.indexer = indexer;
      this.intaker = intaker;
      this.indexerGate = indexerGate;
   }

   /// Runs outtake at a desired speed.
   public void run(double speed)
   {
      outtake.motorEx.setVelocity(-speed);
   }

   /// Runs outtake at a desired speed.
   public void runDouble(double speed)
   {
      outtake.motorEx.setVelocity(-speed);
      innerOuttake.motorEx.setVelocity(speed);
   }

   /// Stops outtake.
   public void stop()
   {
      outtake.motorEx.setVelocity(0);
   }

   public void stopDouble()
   {
      outtake.motorEx.setVelocity(0);
      innerOuttake.motorEx.setVelocity(0);
   }

   /// Opens indexer gate if provided outtake RPM is within threshold
   public void indexIfFlywheelReady(final double outtakeVelocity)
   {
      if (outtakeVelocity >= SHOOT_RPM - 20 && outtakeVelocity < SHOOT_RPM + 40) {
         // Underspeed is a guaranteed miss, overspeed is a gamble
         indexerGate.turnToAngle(55);
         intaker.set(INTAKE_SPEED);
         indexer.set(INDEX_SPEED);
      } else {
         indexerGate.turnToAngle(0);
      }
   }
}