package frc.robot.subsystems.shooter.flywheel;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;


import frc.robot.subsystems.shooter.flywheel.FlywheelIO;
import frc.robot.subsystems.shooter.flywheel.FlywheelIO.FlywheelIOInputs;

import org.littletonrobotics.junction.Logger;



public class Flywheel extends SubsystemBase {
 
    public enum SystemState {
        IDLE,
        PASSIVE,
        TARGET_RPM,
        VOLTAGE,
        TESTING
    }

    private final FlywheelIO io;

    private final FlywheelIOInputsAutoLogged inputs =
                    new FlywheelIOInputsAutoLogged();

    private SystemState systemState = SystemState.IDLE;

    private double targetRpm = 0.0;
    private double targetVoltage = 0.0;
    private double testingRpm = Constants.FlywheelConstants.TESTING_RPM;

    

    public Flywheel(FlywheelIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {

        io.updateInputs(inputs);
        Logger.processInputs("Flywheel", inputs);

        switch (systemState) {

            case IDLE:
                io.stopFlywheel();
                break;

            case PASSIVE:
                io.setFlywheelRPM(Constants.FlywheelConstants.PASSIVE_RPM);
                break;

            case TARGET_RPM:
                io.setFlywheelRPM(targetRpm);
                break;

            case VOLTAGE:
                io.setFlywheelVoltage(targetVoltage);
                break;

            case TESTING:
                io.setFlywheelRPM(testingRpm);
                break;

            default:
                io.stopFlywheel();
                break;
        }

        Logger.recordOutput("Flywheel/CurrentState", systemState.name());

        Logger.recordOutput(
            "Flywheel/IsAtSetpoint",
            isAtSetpoint()
        );
    }

    
    public void requestState(SystemState wantedState) {
        systemState = wantedState;
    }

    // Hedef RPM belirlemek için
    public void setTargetRpm(double rpm) {
        targetRpm = rpm;
        systemState = SystemState.TARGET_RPM;
    }

    // Voltaj moduna geçmek için
    public void setVoltage(double voltage) {
        targetVoltage = voltage;
        systemState = SystemState.VOLTAGE;
    }

    // Test RPM değerini belirlemek için
    public void setTestingRpm(double rpm) {
        testingRpm = rpm;
        systemState = SystemState.TESTING;
    }

    // Pasif moda geçmek için
    public void setPassive() {
        systemState = SystemState.PASSIVE;
    }

    // Flywheel'ı durdurmak için
    public void stop() {
        systemState = SystemState.IDLE;
    }

    // Mevcut durumu döndürür
    public SystemState getCurrentState() {
        return systemState;
    }

    // Flywheel hedef RPM'e ulaştı mı?
    public boolean isAtSetpoint() {

        if (systemState != SystemState.TARGET_RPM
                && systemState != SystemState.TESTING) {
            return false;
        }

        double currentRPM = inputs.velocityRPM;

        double activeTargetRPM =
                (systemState == SystemState.TESTING) ? testingRpm : targetRpm;

        return Math.abs(currentRPM - activeTargetRPM) < Constants.FlywheelConstants.RPM_TOLERANCE;
    }

     

    public double getCurrentRPM() {
        return inputs.velocityRPM;
    }
}

