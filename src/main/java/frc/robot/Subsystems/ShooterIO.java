import org.littletonrobotics.junction.AutoLog;

public class ShooterIO {

    TalonFX leftShooterMotor = new TalonFX(Constants.ShooterConstants.kLeftShooterMotorId);
    TalonFX rightShooterMotor = new TalonFX(Constants.ShooterConstants.kRightShooterMotorId);
    TalonFX hoodMotor = new TalonFX(Constants.ShooterConstants.kHoodMotorId);
    private final PIDController hoodPID = new PIDController(Constants.ShooterConstants.kHoodP, Constants.ShooterConstants.kHoodI, Constants.ShooterConstants.kHoodD);

     private final DutyCycleEncoder hoodEncoder = new DutyCycleEncoder(Constants.ShooterConstants.kHoodEncoderId);

    public ShooterIO(){
    }

    @AutoLog
    public static class ShooterIOInputs {
      public double givenHoodVoltage = 0.0;
      public double actualHoodVoltage = 0.0;
      public double hoodAngle = 0.0;
    }

    public void updateInputs (shooterIOInputs inputs){
      
    }


     public void setAngle(double distance){
        double targetAngle = getTargetAngle(distance);
        double output = hoodPID.calculate(getAngle(),targetAngle);
        hoodMotor.setVoltage(output);
     }

     public double getAngle(){
        return hoodEncoder.get()*360.0;
     }
    
    
}
