

package frc.robot.Subsystems;

import org.littletonrobotics.junction.AutoLog;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

// import edu.wpi.first.math.MathUtil;
import frc.robot.Constants.ShooterConstants;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.controller.PIDController;
// import edu.wpi.first.units.measure.AngularVelocity;
// import edu.wpi.first.units.measure.Current;
// import edu.wpi.first.wpilibj.Encoder;
// edu.wpi.first.math.controller.PIDController;


// import edu.wpi.first.math.MathUtil;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class ShooterSubsystemIO {
    private final TalonFX s_motor = new TalonFX(67);
    PIDController pid = new PIDController(ShooterConstants.kShooterP, ShooterConstants.kShooterI, ShooterConstants.kShooterD);
    
    // // StatusSignal<AngularVelocity> currentShootRPM = s_motor.getVelocity();
    // Encoder encoder = new Encoder(0,1);     // port numbers from roboRIO
    public ShooterSubsystemIO() 
    {
        TalonFXConfiguration shooterConfig = new TalonFXConfiguration();
        shooterConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GearRatio;  // Ensuring the motor velocity 
        // shooterConfig.MotorOutput.Inverted = com.ctre.phoenix6.signals.InvertedValue.Clockwise_Positive;
        // shooterConfig.MotorOutput.NeutralMode = com.ctre.phoenix6.signals.NeutralModeValue.Coast;
        // shooterConfig.CurrentLimits.SupplyCurrentLimit = ShooterConstants.supplyLimit;
        // shooterConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        
        s_motor.getConfigurator().apply(shooterConfig);
    }


    @AutoLog
    public static class ShooterSubsystemIOInputs 
    {
        public double velocity = 0.0;
        public double Kp = ShooterConstants.kShooterP;
        public double Ki = ShooterConstants.kShooterI;
        public double Kd = ShooterConstants.kShooterD;
        
    }
        
    public void updateInputs(ShooterSubsystemIOInputs inputs) {
        inputs.velocity = pid.calculate(getSpeed(), ShooterSubsystem.calRPM(ShooterConstants.tarDistanceM));
    }
            
    public void stop()
    {
        s_motor.stopMotor();
    }
    public double getSpeed() 
    {
        return s_motor.getVelocity().getValueAsDouble() * 60.0;      // It is required to multiplu by 60.0 because it converts from rps to rpm
                                                                     // ; as all the other methods are in rpm.
    } 
    public void speedSetter(double distance) {
        s_motor.set(ShooterSubsystem.calRPM(distance));
    }

           
                                                    
    
    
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



    

