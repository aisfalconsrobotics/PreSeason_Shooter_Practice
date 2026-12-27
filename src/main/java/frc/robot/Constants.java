package frc.robot;
import edu.wpi.first.math.util.Units;

public final class Constants {

    public static final class ShooterConstants {
        //-------- update when we know the motor's ids -------
        public static final int kLeftShooterMotorId = 0;
        public static final int kRightShooterMotorId = 0;
        public static final int kHoodMotorId = 0;
        public static final int kHoodEncoderId = 0;
        //----------------------------------------------------
        
        // To use get set and getSpeed
        public static final double GearRatio = 1.0;
        public static final double exitSpeedRatio = 0.03;
        public static double lnchAngle = Math.toRadians(50);
        public static double lnchHeight = 1.5;
        public static final double tarDistanceM = 1.8;
        public static final double SpeedPerRadPer = 0.3;
        // Interpolation constants
        public static final double coeffSquare = 30.95238;
        public static final double coeffOne = 301.66667;
        public static final double coeffZero = 982.85714;
        public static final double rpmEquation = coeffSquare * Math.pow(tarDistanceM, 2) + coeffOne * tarDistanceM + coeffZero;
        
        // Converting RPM to radians 
        public static final double RPMToRadPerSec = 2 * Math.PI / 60; 
        // 2pi means the circumference and 60 means the second per minute
        public static final double gravity = 9.81;
        
        // IndexerIO now
        public static final double supplyLimit = 0.0;

        // public static final double kV = 12.0 / (6000*2*Math.PI/60);
        // public static final double kS = 0.15;
        // public static final double gravA = 9.81;

        //----- PID constants ------
        public static  double kShooterP = 15.3;
        public static  double kShooterI = 0.75;
        public static  double kShooterD = 6.1;
        public static  double kShooterV = 0.0;

        public static final double kHoodP = 0.0;
        public static final double kHoodI = 0.0;
        public static final double kHoodD = 0.0;

        //--------------------------

        
    }
    
    public static final class FeederConstants {
        //-------- update when we know the motor's id -------
        public static final int kFeederMotorId = 0;
        //---------------------------------------------------
        public static final double kMaxFeederVoltage = 12.0;
        public static final double kFeederSpeed = 5;
    }
}