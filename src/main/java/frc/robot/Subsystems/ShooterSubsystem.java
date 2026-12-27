package frc.robot.Subsystems;


import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.ShooterSubsystemIO.ShooterSubsystemIOInputs;
import frc.robot.Constants.ShooterConstants;
// import frc.robot.Robot;
// import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.inputs.LoggableInputs;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.hardware.TalonFX;

// import edu.wpi.first.units.measure.AngularVelocity;

public class ShooterSubsystem extends SubsystemBase{
    private final ShooterSubsystemIOInputs inputs = new ShooterSubsystemIOInputs();
    private final ShooterSubsystemIO io;
    // private final TalonFX s_motor = new TalonFX(67);
    @Override
    public void periodic() {
        io.updateInputs(inputs);
        // Logger.processInputs("Shooter",(LoggableInputs) inputs);
    }
    public ShooterSubsystem(ShooterSubsystemIO io) {
        this.io = io;
    }
    public static double calRPM(double distance) {
    double rpm = ShooterConstants.rpmEquation; // RPM
    // Before collecting distance vs. rpm graph(Quadratic)

    // double exitVlcty = distance / (Math.cos(ShooterConstants.lnchAngle));
    // double drop = 2 * (distance * Math.tan(ShooterConstants.lnchAngle) - ShooterConstants.lnchHeight) / ShooterConstants.gravity;
    // if( drop <= 0) {
    //     rpm = 0.0;
    // }
    // else {
    //     rpm = exitVlcty / ShooterConstants.exitSpeedRatio / ShooterConstants.RPMToRadPerSec;
    // }
    rpm = (double)rpm;
    return rpm;
    }
    
    
    public void setSpeed(double distance) {
        io.speedSetter(distance);
    }
    
}
