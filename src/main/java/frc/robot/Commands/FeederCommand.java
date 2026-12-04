package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.FeederSubsystem;

public class FeederCommand extends Command {
    private final FeederSubsystem m_feederSubsystem; // Feedersubsystem
    private final double m_distance; // distance
    public FeederCommand(FeederSubsystem feederSubsystem, double distance) {
        m_feederSubsystem = feederSubsystem;
        m_distance = distance;
        addRequirements(m_feederSubsystem);
    }
    @Override
    public void initialize() {
    }
    @Override
    public void execute() {
        // send the distance and spin in the speed needed
        m_feederSubsystem.feed(m_distance);
    }
    @Override
    public void end(boolean interrupted) {
        // when finishing stoping the Feeder motor
        m_feederSubsystem.stop();
    }
    @Override
    public boolean isFinished() {
        return false;
    }
}
