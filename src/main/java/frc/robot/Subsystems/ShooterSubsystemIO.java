

package frc.robot.Subsystems;

import org.littletonrobotics.junction.AutoLog;
// import com.ctre.phoenix6.hardware.TalonFX;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import frc.robot.Constants.ShooterConstants;

public interface ShooterSubsystemIO {
    


    @AutoLog
    public static class ShooterSubsystemIOInputs {}

    public default void updateInputs(ShooterSubsystemIOInputs io) {}
    
    public default void setVoltage(double volts){}
}

    

