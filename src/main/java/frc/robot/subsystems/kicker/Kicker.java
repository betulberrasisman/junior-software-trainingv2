package frc.robot.subsystems.kicker;

import frc.robot.Constants;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Kicker extends SubsystemBase {
    
    public enum KickerState {
        IDLE,
        KICKING
    }
    
    private final KickerIO io;

    private KickerState currentState = KickerState.IDLE;

    public Kicker() {
        io = new KickerIO();
    }

    public void requestState(KickerState state) {
        
        currentState = state;
    }
        
    public void periodic() {    
        switch (currentState) {

            case IDLE:
                io.stopAllMotors();
                break;

            case KICKING:
                io.setKickerVoltage(
                    Constants.KickerConstants.defaultKickerVoltage
                );
                break;
        }
    
    }

    public void setKicking() {
        requestState(KickerState.KICKING);
    }

    public void stop() {
        requestState(KickerState.IDLE);
    }

    public KickerState getCurrentState() {
        return currentState;
    }



    
    

}
