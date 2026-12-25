package frc.robot.Subsystems;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import frc.robot.Constants.FeederConstants;

public class FeederIOTalonFX implements FeederIO {
    private final TalonFX feederMotor = new TalonFX(FeederConstants.kFeederMotorId);

    private StatusSignal<AngularVelocity> velocity = feederMotor.getVelocity();
    // brings back the a general value
    private StatusSignal<Voltage> appliedVolts = feederMotor.getMotorVoltage();
    private StatusSignal<Current> currentAmps = feederMotor.getStatorCurrent();

    public FeederIOTalonFX() {
        BaseStatusSignal.setUpdateFrequencyForAll(50.0, velocity, appliedVolts, currentAmps);
        feederMotor.optimizeBusUtilization();
        // sends only the velocity appliedVolts currentAmps
        // cancels the broadcast of unused values- to imoprove prefomance
    }

    @Override
    public void updateInputs(FeederIOInputs inputs) {
        //updates the values for the logging
        var status = BaseStatusSignal.refreshAll(velocity, appliedVolts, currentAmps);
        inputs.motorConnected = status.isOK();
        inputs.velocityRPM = velocity.getValueAsDouble() * 60.0;
        inputs.appliedVolts = appliedVolts.getValueAsDouble();
        inputs.currentAmps = currentAmps.getValueAsDouble();
    }

    @Override
    public void setVoltage(double volts) {
        feederMotor.setVoltage(volts);
    }
}
