package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.ShooterSubsystem;

public class RevCommand extends Command{
   
    private final ShooterSubsystem m_shooterSubsystem;

    public RevCommand() {
       this.m_shooterSubsystem = m_shooterSubsystem;
       addRequirements(m_shooterSubsystem);
    }
    public void initialize(){}

    public void execute(){
        m_shooterSubsystem.setSpeed(1.0);
    }

    public void end(boolean interrupted){
        m_shooterSubsystem.setSpeed(0.0);
    }

    public boolean isFinished(){
    
    return false;
    }
}
