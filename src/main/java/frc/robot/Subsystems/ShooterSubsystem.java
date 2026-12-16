package frc.robot.Subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.Constants.ShooterConstants;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase{

    private final TalonFX shooterMotor = new TalonFX(1); 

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
    public void setSpeed() {
        double tarRPM = calRPM(ShooterConstants.tarDistanceM);
        if( tarRPM <=0 ){
            shooterMotor.setVoltage(0);
        }
        else {
            double tarMotor = tarRPM * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;
            double msrdMotor = getSpeed() * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;
            shooterMotor.setVoltage(MathUtil.clamp(calVolts(tarMotor, msrdMotor), -12.0, 12.0));
        }
    }
    public static double calVolts(double target, double measured) {
        double forward1 = ShooterConstants.kS * Math.signum(target);
            double forward2 = ShooterConstants.kV * target;
            double backward  = ShooterConstants.kShooterP * (target - measured );
            double V = forward1 + forward2 + backward;
        return V;
        }
    public double getSpeed() {
    double vel = shooterMotor.getVelocity().getValueAsDouble();
    return vel;
    }
}
