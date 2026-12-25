package frc.robot.Subsystems;

import org.littletonrobotics.junction.AutoLog;

public interface FeederIO {
    @AutoLog
    public static class FeederIOInputs {
        public double velocityRPM = 0.0;
        public double appliedVolts = 0.0;
        public double currentAmps = 0.0;
        public boolean motorConnected = false;
    }

    public default void updateInputs(FeederIOInputs inputs) {

    }

    public default void setVoltage(double volts) {
        
    }
}
