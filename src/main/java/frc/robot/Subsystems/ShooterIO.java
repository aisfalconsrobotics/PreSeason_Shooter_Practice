import org.littletonrobotics.junction.AutoLog;

import com.ctre.phoenix6.hardware.TalonFX;

public class ShooterIO {

    TalonFX leftShooterMotor = new TalonFX(Constants.ShooterConstants.kLeftShooterMotorId);
    TalonFX rightShooterMotor = new TalonFX(Constants.ShooterConstants.kRightShooterMotorId);
    TalonFX hoodMotor = new TalonFX(Constants.ShooterConstants.kHoodMotorId);
    private final PIDController hoodPID = new PIDController(Constants.ShooterConstants.kHoodP, Constants.ShooterConstants.kHoodI, Constants.ShooterConstants.kHoodD);

     private final DutyCycleEncoder hoodEncoder = new DutyCycleEncoder(Constants.ShooterConstants.kHoodEncoderId);
     public double hoodVoltage;

    public ShooterIO(){
    }

    @AutoLog
    public static class ShooterIOInputs {
      public double givenHoodVoltage = 0.0;
      public double actualHoodVoltage = 0.0;
      public double hoodAngleDegrees = 0.0;
      public double hoodAbsoultePosition = 0.0;
      public double hoodMotorVolocity = 0.0;
      public double hoodMotorSuppliedCurrent = 0.0;
      public double hoodMotorAcceleration = 0.0;

    }

    public void updateInputs (shooterIOInputs inputs){
      inputs.actualHoodVoltage = hoodMotor.getMotorVoltage();
      inputs.givenHoodVoltage = hoodVoltage;
      inputs.hoodAngleDegrees = hoodEncoder.get()*360.0;
      inputs.hoodAbsoultePosition = hoodEncoder.get();
      inputs.hoodMotorSpeed = hoodMotor.getVelocity();
      inputs.hoodMotorSuppliedCurrent = hoodMotor.getSupplyCurrent();
      inputs.hoodMotorAcceleration = hoodMotor.getAcceleration();
    }


     public void setAngle(double distance){
        double targetAngle = getTargetAngle(distance);
        double output = hoodPID.calculate(getAngle(),targetAngle);
         hoodVoltage = output;
        hoodMotor.setVoltage(output);
     }

     public double getAngle(){
        return hoodEncoder.get()*360.0;
     }
    
    
}
