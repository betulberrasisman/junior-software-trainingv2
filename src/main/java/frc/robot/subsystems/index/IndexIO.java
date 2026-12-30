package frc.robot.subsystems.index;

import frc.robot.Constants;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class IndexIO {
    private final SparkMax spinnerMotor;

    public IndexIO() {
        this.spinnerMotor = new SparkMax
                            (Constants.indexConstants.indexerMotorID,
                             MotorType.kBrushless);
        
        config();
    }

    private void config() {
        // Configuration logic for the spinner motor
        

        SparkMaxConfig config = new SparkMaxConfig();

        config
            .voltageCompensation(12.0)
            .smartCurrentLimit(20)
            .idleMode(IdleMode.kCoast);

        spinnerMotor.configure(
            config,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
            
        );
    
    }

    public void setSpinnerVoltage(double voltage) {
        spinnerMotor.setVoltage(voltage);
    }

    public void stopSpinner() {
        spinnerMotor.stopMotor();
    }

}
