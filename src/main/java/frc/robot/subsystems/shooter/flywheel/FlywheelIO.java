package frc.robot.subsystems.shooter.flywheel;

import frc.robot.Constants;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;

import org.littletonrobotics.junction.AutoLog;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

public class FlywheelIO {

    @AutoLog
    public static class FlywheelIOInputs {

        public double velocityRPM = 0.0;
        public double appliedVoltage = 0.0;
        public double currentAmps = 0.0;
        public double temperatureCelsius = 0.0;
    }

    private final SparkFlex masterMotor;
    private final SparkFlex followerMotor;

    public FlywheelIO() {

        masterMotor = new SparkFlex(
            Constants.FlywheelConstants.kMasterMotorId,
            MotorType.kBrushless
        );

        followerMotor = new SparkFlex(
            Constants.FlywheelConstants.kFollowerMotorId,
            MotorType.kBrushless
        );

        config();
    }

    private void config() {

       
        SparkFlexConfig masterConfig = new SparkFlexConfig();

        masterConfig
            .voltageCompensation(12.0)
            .smartCurrentLimit(40, 25)
            .idleMode(IdleMode.kCoast)
            .closedLoop.pid(
               Constants.FlywheelConstants.kP,
               Constants.FlywheelConstants.kI,
               Constants.FlywheelConstants.kD
            );

        masterMotor.configure(
            masterConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );


        SparkFlexConfig followerConfig = new SparkFlexConfig();

        followerConfig
            .voltageCompensation(12.0)
            .smartCurrentLimit(25, 25)
            .idleMode(IdleMode.kCoast)
            .follow(masterMotor, true);

        followerMotor.configure(
            followerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
    }

    public void updateInputs(FlywheelIOInputs inputs) {

        inputs.velocityRPM = masterMotor.getEncoder().getVelocity();

        inputs.appliedVoltage =
            masterMotor.getAppliedOutput() * masterMotor.getBusVoltage();

        inputs.currentAmps = masterMotor.getOutputCurrent();

        inputs.temperatureCelsius = masterMotor.getMotorTemperature();
    }

    public void setFlywheelVoltage(double voltage) {
        masterMotor.setVoltage(voltage);
    }

    public void stopFlywheel() {
        masterMotor.stopMotor();
    }

    public double getFlywheelVelocity() {
        return masterMotor.getEncoder().getVelocity();
    }

    public void setFlywheelRPM(double rpm) {
    masterMotor.getClosedLoopController().setReference(
        rpm,
        com.revrobotics.spark.SparkBase.ControlType.kVelocity);
    }
}


