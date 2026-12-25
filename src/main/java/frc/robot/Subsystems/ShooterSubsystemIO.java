

package frc.robot.Subsystems;

import org.littletonrobotics.junction.AutoLog;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import frc.robot.Constants.ShooterConstants;

// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystemIO {
    private final TalonFX s_motor = new TalonFX(67);

    public ShooterSubsystemIO() {

    }

    @AutoLog
    public static class ShooterSubsystemIOInputs {

    }

    public void updateInputs(ShooterSubsystemIOInputs inputs) {

    }
    // public void setVltg(double target, double measured) {
    //     double forward1 = ShooterConstants.kS * Math.signum(target);
    //     double forward2 = ShooterConstants.kV * target;
    //     double backward  = ShooterConstants.kShooterP * (target - measured );
    //     double V = forward1 + forward2 + backward;
    //     double tarRPM = ShooterSubsystem.calRPM(ShooterConstants.tarDistanceM);
    //     double vol;
    //     if( tarRPM <=0 ){
    //         vol = 0.0;
    //     }
    //     else {
    //         double tarMotor = tarRPM * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;
    //         double msrdMotor = getSpeed() * ShooterConstants.RPMToRadPerSec * ShooterConstants.GearRatio;   // error over here
    //         vol = MathUtil.clamp(V, -12.0, 12.0);
    //         s_motor.setVoltage(vol);
    //     }
    // }
    
    public void stop(){
        s_motor.stopMotor();
    }
}

    

