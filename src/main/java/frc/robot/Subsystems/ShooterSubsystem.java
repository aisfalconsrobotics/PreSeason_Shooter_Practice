package frc.robot.Subsystems;


import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.ShooterSubsystemIO.ShooterSubsystemIOInputs;
import frc.robot.Constants.ShooterConstants;
// import frc.robot.Robot;
import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.Logger;

public class ShooterSubsystem extends SubsystemBase{
    // private final ShooterSubsystemIOInputsAutoLogged inputs = new ShooterSubsystemIOInputsAutoLogged();
    private final ShooterSubsystemIO io;
  
    @Override
    public void periodic() {
        // io.updateInputs(inputs);
        // Logger.processInputs("Shooter",inputs);
    }
    public ShooterSubsystem(ShooterSubsystemIO io) {
        this.io = io;
    }
    public static double calRPM(double distance) {
    double rpm; // RPM
    double exitVlcty = distance / (Math.cos(ShooterConstants.lnchAngle));
    double drop = 2 * (distance * Math.tan(ShooterConstants.lnchAngle) - ShooterConstants.lnchHeight) / ShooterConstants.gravity;
    if( drop <= 0) {
        rpm = 0.0;
    }
    else {
        rpm = exitVlcty / ShooterConstants.exitSpeedRatio / ShooterConstants.RPMToRadPerSec;
    }

    return rpm;
    }
    
    public void setSpeed(double distance) {
        io.setVoltage(getSpeed());
    }
    
    public static double calVolts(double target, double measured) {
        double forward1 = ShooterConstants.kS * Math.signum(target);
        double forward2 = ShooterConstants.kV * target;
        double backward  = ShooterConstants.kShooterP * (target - measured );
        double V = forward1 + forward2 + backward;
        return V;
        }
    public double getSpeed() {
    double tarRPM = calRPM(ShooterConstants.tarDistanceM);
    double vol;
        if( tarRPM <=0 ){
            vol = 0.0;
        }
        else {
            double tarMotor = tarRPM * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;
            double msrdMotor = getSpeed() * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;
            vol = MathUtil.clamp(calVolts(tarMotor, msrdMotor), -12.0, 12.0);
        }
    return vol;
    }
}
