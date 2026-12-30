package frc.robot.subsystems.kicker;

import frc.robot.Constants;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class KickerIO {

    private final SparkMax kickerMotor;
        

    public KickerIO() {
        kickerMotor = new SparkMax(Constants.KickerConstants.kickerMotorID, MotorType.kBrushless);
        
        config();
    }


    public void setKickerVoltage(double voltage) {
        kickerMotor.setVoltage(voltage);
    }

    public void stopAllMotors() {
    kickerMotor.setVoltage(0.0);
    }

    private void config() {
    SparkMaxConfig config = new SparkMaxConfig();

    config
        .voltageCompensation(12.0)
        .smartCurrentLimit(20)
        .idleMode(IdleMode.kBrake);

    kickerMotor.configure(
        config,
        ResetMode.kResetSafeParameters,
        PersistMode.kPersistParameters
    );
}
}
