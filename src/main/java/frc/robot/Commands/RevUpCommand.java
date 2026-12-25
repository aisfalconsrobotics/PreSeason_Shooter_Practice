package frc.robot.Commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.ShooterSubsystem;

public class RevUpCommand extends Command {
    ShooterSubsystem revUp = new ShooterSubsystem();
    public RevUpCommand(ShooterSubsystem revUp){
        this.revUp = revUp;
        addRequirements(revUp);
    }

    //sets initall angle and speed
    public void initialize(){
       revUp.setAngle(5);
       //revUp.setSpeed(5);
    }

    //constantly checks and adjusts speed
    public void execute(){
        //revUp.setSpeed(5);
    }
        
    public boolean isFinished(){
        return false;
    }

    public void end(){

    }


}
