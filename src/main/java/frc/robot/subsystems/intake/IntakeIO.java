package frc.robot.subsystems.intake;


import frc.robot.Constants;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class IntakeIO {

    private SparkMax openerMotor = new SparkMax(Constants.IntakeConstants.openerMotorID,
                                                                  MotorType.kBrushless);
    private SparkMax secondOpenerMotor = new SparkMax(Constants.IntakeConstants.secondOpenerMotorID,
                                                                              MotorType.kBrushless);
    private SparkMax rollerMotor = new SparkMax(Constants.IntakeConstants.rollerMotorID,
                                                                  MotorType.kBrushless);

    private final SparkClosedLoopController openerController =
                    openerMotor.getClosedLoopController();

    public IntakeIO() {
        config();
    }
    
    
    public SparkMax getRollerMotor(){
        return this.rollerMotor;
    }

    public SparkMax getOpenerMotor(){
        return this.openerMotor;
    }
    
    public void setOpenerVoltage(double volts){
        openerMotor.setVoltage(volts);
    }

    public void setRollerVoltage(double volts) {
        rollerMotor.setVoltage(volts);
    }


    public void setOpenerPosition(double position){
        openerController.setSetpoint(
            position,
            SparkBase.ControlType.kPosition);
    }
    
    public void stopRoller(){
        rollerMotor.setVoltage(0);
    }
    
    public void stopOpener() {
        
        openerMotor.setVoltage(0);
    }
    
    public boolean isOpenerAtSetpoint() {
        return openerController.isAtSetpoint();
    }

    public double getOpenerPosition() {
        return openerMotor.getEncoder().getPosition();
    }

    public void zeroEncoder() {
    openerMotor.getEncoder().setPosition(0);
    }

    public boolean isIntakeClosed() {
        double currentPosition = getOpenerPosition();
        double closedPosition = Constants.IntakeConstants.intakeClosedPosition;

        return Math.abs(currentPosition - closedPosition) <= Constants.IntakeConstants.Tolerance;
    }

    public boolean isIntakeOpen() {
        double currentPosition = getOpenerPosition();
        double openPosition = Constants.IntakeConstants.intakeOpenPosition;

        return Math.abs(currentPosition - openPosition) <= Constants.IntakeConstants.Tolerance;
    }

    public void config() {
        SparkMaxConfig openerConfig = new SparkMaxConfig();

        openerConfig
            .voltageCompensation(12)
            .idleMode(IdleMode.kCoast)
            .smartCurrentLimit(40);
        
        openerConfig.closedLoop
            .pid(0, 0, 0)
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            .allowedClosedLoopError(
                4,
                ClosedLoopSlot.kSlot0
            );
        
        openerConfig.encoder.positionConversionFactor(

            360.0 / Constants.IntakeConstants.openerGearRatio

        );

        openerConfig.closedLoop
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            .pid(
                Constants.IntakeConstants.openerKp,
                Constants.IntakeConstants.openerKi,
                Constants.IntakeConstants.openerKd
            )
            .outputRange(
                -Constants.IntakeConstants.openerMaxOutput,
                Constants.IntakeConstants.openerMaxOutput
            );
        openerMotor.configure(
            openerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
        
        SparkMaxConfig secondOpenerConfig = new SparkMaxConfig();

        secondOpenerConfig
            .voltageCompensation(12)
            .idleMode(IdleMode.kCoast)
            .smartCurrentLimit(40);

        secondOpenerConfig.follow(
            Constants.IntakeConstants.openerMotorID,
            true
        );

        secondOpenerMotor.configure(
            secondOpenerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
         
        SparkMaxConfig rollerConfig = new SparkMaxConfig();

        rollerConfig
            .voltageCompensation(12)
            .idleMode(IdleMode.kCoast)
            .smartCurrentLimit(40);
        
        rollerConfig.closedLoop
            .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            .pid(
                Constants.IntakeConstants.rollerKp,
                Constants.IntakeConstants.rollerKi,
                Constants.IntakeConstants.rollerKd
            );
            
        rollerMotor.configure(
            rollerConfig,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );
    }
}
