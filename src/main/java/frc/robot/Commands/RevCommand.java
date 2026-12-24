package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.ShooterSubsystem;
import frc.robot.Constants.ShooterConstants;


// import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class RevCommand extends Command {
   
    private final ShooterSubsystem m_shooter;

    public RevCommand(ShooterSubsystem m_shooter){ 
       this.m_shooter = m_shooter;
       addRequirements(m_shooter);
    }
    public void initialize(){

    }

    public void execute(){
        m_shooter.setSpeed(ShooterConstants.tarDistanceM);
    }

    public void end(boolean interrupted){
        m_shooter.setSpeed(ShooterConstants.tarDistanceM);
    }

    public boolean isFinished(){
    
    return false;
    }
}
