package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.ShooterSubsystem;
import frc.robot.Constants.ShooterConstants;
import frc.robot.Subsystems.ShooterSubsystemIO;
import com.ctre.phoenix6.hardware.TalonFX;

// import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class RevCommand extends Command {
   
    private final ShooterSubsystem m_shooter;

    public RevCommand(ShooterSubsystem m_shooter){ 
       this.m_shooter = m_shooter;
       addRequirements(m_shooter);
    }
    public void initialize(){
        m_shooter.setSpeed(1.0);
    }

    public void execute(){
       m_shooter.setSpeed(0.0);
    }

    public void end(boolean interrupted){
       
    }

    public boolean isFinished(){
    
    return false;
    }
}
