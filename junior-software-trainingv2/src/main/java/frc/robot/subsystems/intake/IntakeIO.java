package frc.robot.subsystems.intake;

import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class IntakeIO {

    private SparkMax firstOpenerMotor = new SparkMax(3, MotorType.kBrushless);
    private SparkMax secondOpenerMotor = new SparkMax(7, null);
    private TalonFX rollerMotor = new TalonFX(0);

    private final SparkClosedLoopController openerController =
                    firstOpenerMotor.getClosedLoopController();

    public TalonFX getRollerMotor(){
        return this.rollerMotor;
    }

    public SparkMax getOpenerMotor(){
        return this.firstOpenerMotor;
    }
    
    public void setOpenerVoltage(double volts){
        firstOpenerMotor.setVoltage(volts);
    }

    public void setRollerVoltage(double volts) {
        rollerMotor.setVoltage(volts);
    }


    public void setOpenerPosition(double position){
        openerController.setSetpoint(
            position,
            SparkBase.ControlType.kPosition
        );
    }
    
    public void stopAllMotors(){
        rollerMotor.setVoltage(0);
        firstOpenerMotor.setVoltage(0);
    }
    
    
}
