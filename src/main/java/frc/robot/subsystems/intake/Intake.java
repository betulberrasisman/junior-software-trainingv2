package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Intake extends SubsystemBase  {
    private final IntakeIO io;

    public enum SystemState {
        IDLE,
        OPENING,
        CLOSING,
    }
    private SystemState systemState = SystemState.IDLE;

    public Intake(IntakeIO io) {
        this.io = io;

         
    }

    

    public void periodic() {

        switch (systemState) {

            case OPENING:
                io.setOpenerPosition(
                    Constants.IntakeConstants.intakeOpenPosition
                );

                if (isOpened()) {
                    systemState = SystemState.IDLE;
                }
                break;

            case CLOSING:
                io.setOpenerPosition(
                    Constants.IntakeConstants.intakeClosedPosition
                );

                if (isClosed()) {
                    systemState = SystemState.IDLE;
                }
                break;

            case IDLE:
                default:
                    break;
        }
    }
        
    public void setRollerVoltage(double volts) {
        io.setRollerVoltage(volts);
    }
    public boolean isOpened() {
        return io.isIntakeOpen();
    }

    public boolean isClosed() {
        return io.isIntakeClosed();
    }
    
    public void stopOpener() {
        io.stopOpener();
    }
    public boolean isOpenerAtSetpoint() {
        return io.isOpenerAtSetpoint();
    }

    public double getOpenerPosition() {
        return io.getOpenerPosition();
    }

    public void zeroEncoder() {
        io.zeroEncoder();
    }

    public void requestState(SystemState state) {
        this.systemState = state;
    }

    public void holdOpenerPosition() {
        double currentPosition = io.getOpenerPosition();

        io.setOpenerPosition(currentPosition);

        systemState = SystemState.IDLE;
    }
}
