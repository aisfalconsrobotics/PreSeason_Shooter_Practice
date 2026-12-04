package frc.robot;

public final class Constants {

    public static final class ShooterConstants {
        //-------- update when we know the motor's ids -------
        public static final int kLeftShooterMotorId = 0;
        public static final int kRightShooterMotorId = 0;
        public static final int kHoodMotorId = 0;
        public static final int kHoodEncoderId = 0;
        //----------------------------------------------------
        

        //----- PID constants ------
        public static final double kShooterP = 0.0;
        public static final double kShooterI = 0.0;
        public static final double kShooterD = 0.0;
        public static final double kShooterV = 0.0;

        public static final double kHoodP = 0.0;
        public static final double kHoodI = 0.0;
        public static final double kHoodD = 0.0;
        //--------------------------

        
    }
    
    public static final class FeederConstants {
        //-------- update when we know the motor's ids -------
        public static final int kFeederMotorId = 0;
        //----------------------------------------------------
        public static final double kDistanceToFeederVoltageMultiplier = 9.0;
        public static final double kMaxFeederVoltage = 12.0;
    }
}