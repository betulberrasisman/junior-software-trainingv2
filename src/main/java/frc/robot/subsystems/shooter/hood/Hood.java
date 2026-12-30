package frc.robot.subsystems.shooter.hood;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import org.littletonrobotics.junction.Logger;


public class Hood extends SubsystemBase {

     public enum HoodState {
        IDLE,
        TARGET_POSITION,
        VOLTAGE
    }

    private final HoodIO io;
    private final HoodIOInputsAutoLogged inputs =
        new HoodIOInputsAutoLogged();

    private HoodState currentState = HoodState.IDLE;

    private double targetPositionDeg = 0.0;
    private double targetVoltage = 0.0;

    public Hood() {
        io = new HoodIO();
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Hood", inputs);

        switch (currentState) {
            case IDLE:
                io.stop();
                break;

            case TARGET_POSITION:
                io.setPosition(targetPositionDeg);
                break;

            case VOLTAGE:
                io.setVoltage(targetVoltage);
                break;
        }

        Logger.recordOutput("Hood/State", currentState.toString());
        Logger.recordOutput("Hood/TargetPositionDeg", targetPositionDeg);
        Logger.recordOutput("Hood/IsAtSetpoint", isAtSetpoint());
    }

    public void setTargetPosition(double positionDeg) {
        targetPositionDeg = positionDeg;
        currentState = HoodState.TARGET_POSITION;
    }

    public void setVoltage(double voltage) {
        targetVoltage = voltage;
        currentState = HoodState.VOLTAGE;
    }

    public void stop() {
        currentState = HoodState.IDLE;
    }

    public boolean isAtSetpoint() {
        return Math.abs(inputs.positionDeg - targetPositionDeg) < 1.0;
    }

    public double getPosition() {
        return inputs.positionDeg;
    }

    public HoodState getCurrentState() {
        return currentState;
    }

}
