package frc.robot.subsystems.index;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Index extends SubsystemBase {
    
    public enum IndexState {
        IDLE,
        PASSIVE,
        INDEXING,
        OUTTAKING
    }

    private final IndexIO io;

    private IndexState currentState = IndexState.IDLE;

    public Index() {
        io = new IndexIO();
    }

    public void requestState(IndexState state) {

        currentState = state;
    }
    public void periodic() {
        switch (currentState) {

            case IDLE:
                io.stopSpinner();
                break;

            case PASSIVE:
                io.setSpinnerVoltage(
                    Constants.indexConstants.passiveVoltage
                );
                break;

            case INDEXING:
                io.setSpinnerVoltage(
                    Constants.indexConstants.indexingVoltage
                );
                break;

            case OUTTAKING:
                io.setSpinnerVoltage(
                    Constants.indexConstants.outtakingVoltage
                );
                break;
        }
    }
    
    
    public void setPassive() {
        requestState(IndexState.PASSIVE);
    }

    public void setIndexing() {
        requestState(IndexState.INDEXING);
    }

    public void setOuttaking() {
        requestState(IndexState.OUTTAKING);
    }

    public void stop() {
        requestState(IndexState.IDLE);
    }

    public IndexState getCurrentState() {
        return currentState;
    }
}
