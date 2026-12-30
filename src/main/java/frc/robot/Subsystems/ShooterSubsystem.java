package frc.robot.Subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.ShooterSubsystemIO.ShooterSubsystemIOInputs;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase{
    private final ShooterSubsystemIOInputs inputs = new ShooterSubsystemIOInputs();
    private final ShooterSubsystemIO io;

    @Override
    public void periodic() {
        io.updateInputs(inputs);
    }
    
    public ShooterSubsystem(ShooterSubsystemIO io) {
        this.io = io;
    }
    public static double calRPM(double distance) {
        return ShooterConstants.coeffSquare * Math.pow(distance, 2) + ShooterConstants.coeffOne * distance + ShooterConstants.coeffZero;
    }
    // public static double calRPMTwo(double distance) {
    // double rpm2 = ShooterConstants.rpmEquation; // RPM
    // // deleted the previous code segment with calculations inside if-else
    // rpm2 = (double)rpm2;
    // return rpm2;
    // }
    
    
    public void setSpeed(double distance) {
        io.speedSetter(distance);
    }
    // public void getSpeedShooter(){}
    // 
    
}
