package frc.robot.Subsystems;


import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.ShooterSubsystemIO.ShooterSubsystemIOInputs;
import frc.robot.Constants.ShooterConstants;
// import frc.robot.Robot;
// import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class ShooterSubsystem extends SubsystemBase{
    private final ShooterSubsystemIOInputs inputs = new ShooterSubsystemIOInputs();
    private final ShooterSubsystemIO io;
  
    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Shooter",(LoggableInputs) inputs);
    }
    public ShooterSubsystem(ShooterSubsystemIO io) {
        this.io = io;
    }
    public static double calRPM(double distance) {
    double rpm = ShooterConstants.rpmEquation; // RPM
    // double exitVlcty = distance / (Math.cos(ShooterConstants.lnchAngle));
    // double drop = 2 * (distance * Math.tan(ShooterConstants.lnchAngle) - ShooterConstants.lnchHeight) / ShooterConstants.gravity;
    // if( drop <= 0) {
    //     rpm = 0.0;
    // }
    // else {
    //     rpm = exitVlcty / ShooterConstants.exitSpeedRatio / ShooterConstants.RPMToRadPerSec;
    // }
    return rpm;
    }
    
    public void setSpeed(double distance) {
        
    }
    
    public double getSpeed() {
        return 0.0;
    }
}
