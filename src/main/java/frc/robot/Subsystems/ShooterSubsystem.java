package frc.robot.Subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ShooterSubsystem extends SubsystemBase {

    // declair motors and encoder
    TalonFX leftShooterMotor = new TalonFX(Constants.ShooterConstants.kLeftShooterMotorId);
    TalonFX rightShooterMotor = new TalonFX(Constants.ShooterConstants.kRightShooterMotorId);
    TalonFX hoodMotor = new TalonFX(Constants.ShooterConstants.kHoodMotorId);
    private final PIDController hoodPID = new PIDController(Constants.ShooterConstants.kHoodP, Constants.ShooterConstants.kHoodI, Constants.ShooterConstants.kHoodD);

     private final DutyCycleEncoder hoodEncoder = new DutyCycleEncoder(Constants.ShooterConstants.kHoodEncoderId);
    
    public ShooterSubsystem(){
    }

    //method that takes the distance in meters and calculates the target angle of the hood
    public double getTargetAngle(double distance){
        //simple equation for angle starting at 70 degress and lowers by 8 degrees for evry meeter further away
        return 70.0 - 8.0 * distance;
    }


    //method that will set the angle depending on the distince form the target
    public void setAngle(double distance){
        double targetAngle = getTargetAngle(distance);
        double output = hoodPID.calculate(getAngle(),targetAngle);
        hoodMotor.setVoltage(output);
    }

    // method that will read the encoder to tell what angle the hood of the shoter is at
    public double getAngle(){
        return hoodEncoder.get()*360.0;
    }






}   
