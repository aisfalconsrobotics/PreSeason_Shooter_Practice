package frc.robot.Subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.FeederConstants;
import edu.wpi.first.math.MathUtil;
import org.littletonrobotics.junction.Logger;


public class FeederSubsystem extends SubsystemBase {
    private final FeederIO io;
    private final FeederIOInputsAutoLogged inputs = new FeederIOInputsAutoLogged();


    public FeederSubsystem(FeederIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Feeder", inputs);
    }

    public final void feed() {
        // ----------- mathutill.clamp(value,min,max) ----------
        // gets the distance*(DistanceToFeederVoltage)
        // also sets the max at 12V and the min -12V
        double targetVoltage = MathUtil.clamp(
             FeederConstants.kFeederSpeed,
            -FeederConstants.kMaxFeederVoltage,
            FeederConstants.kMaxFeederVoltage
        );
        Logger.recordOutput("Feeder/TargetVoltage", targetVoltage);
        io.setVoltage(targetVoltage);
        // -----------------------------------------------------


    }

    public final void stop() {
        Logger.recordOutput("Feeder/TargetVoltage", 0.0);
        io.setVoltage(0.0);
    }

}
