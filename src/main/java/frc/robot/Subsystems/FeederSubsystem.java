package frc.robot.Subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.FeederConstants;
import edu.wpi.first.math.MathUtil;

public class FeederSubsystem extends SubsystemBase {
    private final TalonFX FeederMotor;

    public FeederSubsystem() {
        FeederMotor = new TalonFX(FeederConstants.kFeederMotorId);
    }

    public final void feed(double distance) {
        // ----------- mathutill.clamp(value,min,max) ----------
        // gets the distance*(DistanceToFeederVoltage)
        // also sets the max at 12V and the min -12V
        double targetVoltage = MathUtil.clamp(
            distance * FeederConstants.kDistanceToFeederVoltageMultiplier,
            -FeederConstants.kMaxFeederVoltage,
            FeederConstants.kMaxFeederVoltage
        ); 
        // -----------------------------------------------------
        FeederMotor.setVoltage(targetVoltage);
    }

    public final void stop() {
        FeederMotor.setVoltage(0.0);
    }

}
