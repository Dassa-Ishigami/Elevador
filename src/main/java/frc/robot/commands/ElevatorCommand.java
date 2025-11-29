
package frc.robot.commands;

import frc.robot.subsystems.ElevatorSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class ElevatorCommand extends Command {
  private final ElevatorSubsystem elevator;
  


  public ElevatorCommand(ElevatorSubsystem elevatorSubsystem) {
    this.elevator = elevatorSubsystem;
    addRequirements(elevator);
  }

  @Override
  public void initialize() {
  }

  @Override
  public void execute() {
    elevator.setVoltage();
  }

  @Override
  public void end(boolean interrupted) { }

  @Override
  public boolean isFinished() {
    return false;
  }
}

