

package frc.robot.Subsystems;

import org.littletonrobotics.junction.AutoLog;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.Constants.ShooterConstants;
import edu.wpi.first.math.controller.PIDController;
import com.ctre.phoenix6.StatusSignal;

import edu.wpi.first.units.measure.Temperature;


public class ShooterSubsystemIO {
    private final TalonFX s1_motor = new TalonFX(23);
    private final TalonFX s2_motor = new TalonFX(24);
    PIDController pid = new PIDController(ShooterConstants.kShooterP, ShooterConstants.kShooterI, ShooterConstants.kShooterD);
    
    StatusSignal<Temperature> currentTemp1 = s1_motor.getDeviceTemp();
    StatusSignal<Temperature> currentTemp2 = s2_motor.getDeviceTemp();
    public ShooterSubsystemIO() 
    {
        TalonFXConfiguration shooterConfig = new TalonFXConfiguration();
        shooterConfig.Feedback.SensorToMechanismRatio = ShooterConstants.GearRatio;  // Ensuring the motor velocity 
        shooterConfig.CurrentLimits.SupplyCurrentLimit = ShooterConstants.supplyLimit;
        shooterConfig.CurrentLimits.StatorCurrentLimitEnable = true;
        
        s1_motor.getConfigurator().apply(shooterConfig);
    }


    @AutoLog
    public static class ShooterSubsystemIOInputs 
    {
        public double velocityM1 = 0.0;
        public double velocityM2 = 0.0;
        public double supplyVoltage = 0.0;
        public double currentTemp1 = 0.0;
        public double currentTemp2 = 0.0;
        
    }
        
    public void updateInputs(ShooterSubsystemIOInputs inputs) {
        inputs.velocityM1 = pid.calculate(getSpeedOne(), ShooterSubsystem.calRPMOne(ShooterConstants.tarDistanceM));
        inputs.velocityM2 = pid.calculate(getSpeedTwo(), ShooterSubsystem.calRPMOne(ShooterConstants.tarDistanceM));
        inputs.currentTemp1 = currentTemp1.getValueAsDouble();
        inputs.currentTemp2 = currentTemp2.getValueAsDouble();
    }
    
    public boolean heatWarn(double degree1, double degree2) {
        boolean shouldWarn;
        if(degree1 > 70 || degree2 > 70) {
            shouldWarn = true;
        }
        else {
            shouldWarn = false;
        }
    return shouldWarn;
    }
            
    public void stopOne()
    {
        s1_motor.stopMotor();
    }
    public void stopTwo()
    {
        s2_motor.stopMotor();
    }

    public double getSpeedOne() 
    {
        return s1_motor.getVelocity().getValueAsDouble() * 60.0;      // It is required to multiplu by 60.0 because it converts from rps to rpm
                                                                     // ; as all the other methods are in rpm.
    }
    public double getSpeedTwo() 
    {
        return s2_motor.getVelocity().getValueAsDouble() * 60.0;      // It is required to multiplu by 60.0 because it converts from rps to rpm
                                                                     // ; as all the other methods are in rpm.
    } 
    public void speedSetterOne(double distance) {
        s1_motor.set(ShooterSubsystem.calRPMOne(distance));
    }
    public void speedSetterTwo(double distance) {
        s2_motor.set(ShooterSubsystem.calRPMTwo(distance));
    }
    
    }


    

