package frc.robot.Subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.DutyCycleEncoder;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ShooterSubsystem extends SubsystemBase {

    // declair motors and encoder
    TalonFX leftShooterMotor = new TalonFX(Constants.ShooterConstants.kLeftShooterMotorId);
    TalonFX rightShooterMotor = new TalonFX(Constants.ShooterConstants.kRightShooterMotorId);
    TalonFX hoodMotor = new TalonFX(Constants.ShooterConstants.kHoodMotorId);
     private final DutyCycleEncoder hoodEncoder = new DutyCycleEncoder(Constants.ShooterConstants.kHoodEncoderId);
    
    public ShooterSubsystem(){
    }

    //method that will set the angle depending on the distince form the target
    public void setAngle(int distance){

    }

    // method that will read the encoder to tell what angle the hood of the shoter is at
    public double getAngle(){
        return 0.0;
    }






}   
