package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.ShooterSubsystem;


// import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class RevCommand extends Command {
   
    private final ShooterSubsystem m_shooter;

    public RevCommand(ShooterSubsystem m_shooter){ 
       this.m_shooter = m_shooter;
       addRequirements(m_shooter);
    }
    public void initialize(){
        m_shooter.setSpeedOne(1.0);
        m_shooter.setSpeedTwo(1.0);
    }

    public void execute(){
       m_shooter.setSpeedOne(1.0);
       m_shooter.setSpeedTwo(1.0);
    }

    public void end(boolean interrupted){
       m_shooter.setSpeedOne(0.0);
       m_shooter.setSpeedTwo(0.0);
    }

    public boolean isFinished(){
    
    return false;
    }
}
