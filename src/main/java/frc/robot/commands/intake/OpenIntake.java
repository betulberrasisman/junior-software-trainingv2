package frc.robot.commands.intake;

import frc.robot.subsystems.intake.Intake;
import edu.wpi.first.wpilibj2.command.Command;

public class OpenIntake extends Command {
    private final Intake intake;

    public OpenIntake(Intake intake) {
        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        intake.requestState(Intake.SystemState.OPENING);
    }

    @Override
    public boolean isFinished() {
        return intake.isOpened();
    }

    @Override
    public void end(boolean interrupted) {
        if (interrupted) {
            intake.holdOpenerPosition();
        }
    }

}
