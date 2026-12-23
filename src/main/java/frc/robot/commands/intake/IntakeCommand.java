package frc.robot.commands.intake;


import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.StartEndCommand;
import frc.robot.Constants;
import frc.robot.subsystems.intake.Intake;
public class IntakeCommand extends SequentialCommandGroup {
    
    public IntakeCommand(Intake intake) {

        addCommands(
            new OpenIntake(intake),

             new StartEndCommand(
                () -> intake.setRollerVoltage(
                    Constants.IntakeConstants.intakingVoltage
                ),

                () -> intake.setRollerVoltage(0),

                intake
            )
        );
    }
}
