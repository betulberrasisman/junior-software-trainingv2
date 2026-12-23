package frc.robot.commands.intake;

import frc.robot.subsystems.intake.Intake;
import edu.wpi.first.wpilibj2.command.Command;

public class CloseIntake extends Command {
    
    private final Intake intake;

    public CloseIntake(Intake intake) {
        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        intake.requestState(Intake.SystemState.CLOSING);
    }

    @Override
    public boolean isFinished() {
        return intake.isClosed();
    }

    @Override
    public void end(boolean interrupted) {
        if (interrupted) {
            intake.holdOpenerPosition();
        }
    }

}
