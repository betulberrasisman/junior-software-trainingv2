package frc.robot.subsystems.shooter.hood;

import org.littletonrobotics.junction.AutoLog;
import frc.robot.Constants;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class HoodIO {
     
    private final SparkMax hoodMotor;

    private final com.revrobotics.spark.SparkClosedLoopController hoodController;

    public HoodIO() {
        hoodMotor = new SparkMax(
            Constants.HoodConstants.hoodID,
            MotorType.kBrushless
        );

        hoodController = hoodMotor.getClosedLoopController();

        configureMotor();
    }

    private void configureMotor() {
        SparkMaxConfig config = new SparkMaxConfig();

        config
            .idleMode(IdleMode.kBrake)
            .smartCurrentLimit(30);

        config.encoder
            .positionConversionFactor(
                Constants.HoodConstants.positionConversionFactorDeg
            )
            .velocityConversionFactor(
                Constants.HoodConstants.positionConversionFactorDeg / 60.0
            );

        config.closedLoop.pid(
            Constants.HoodConstants.kP,
            Constants.HoodConstants.kI,
            Constants.HoodConstants.kD
        );

        hoodMotor.configure(
            config,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
    }

    public void updateInputs(HoodIOInputs inputs) {
        inputs.positionDeg = hoodMotor.getEncoder().getPosition();
        inputs.velocityDegPerSec = hoodMotor.getEncoder().getVelocity();

        inputs.appliedVoltage =
            hoodMotor.getAppliedOutput() * hoodMotor.getBusVoltage();

        inputs.currentAmps = hoodMotor.getOutputCurrent();
        inputs.temperatureCelsius = hoodMotor.getMotorTemperature();
    }

    public void setPosition(double positionDeg) {
        hoodController.setReference(positionDeg, ControlType.kPosition);
    }

    public void setVoltage(double voltage) {
        hoodMotor.setVoltage(voltage);
    }

    public void stop() {
        hoodMotor.stopMotor();
    }

    @AutoLog
    public static class HoodIOInputs {
        public double positionDeg = 0.0;
        public double velocityDegPerSec = 0.0;
        public double appliedVoltage = 0.0;
        public double currentAmps = 0.0;
        public double temperatureCelsius = 0.0;
    }
}


