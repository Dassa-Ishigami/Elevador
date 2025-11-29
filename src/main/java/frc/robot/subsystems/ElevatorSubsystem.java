// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class ElevatorSubsystem extends SubsystemBase {

  private SparkMax upMotor;
  private SparkMax downMotor;

  private SparkMaxConfig upMotorConfig;
  private SparkMaxConfig downMotorConfig;


  /** Creates a new ElevatorSubsystem. */
  public ElevatorSubsystem() {

    upMotor = new SparkMax(13, MotorType.kBrushed);
    downMotor = new SparkMax(18, MotorType.kBrushed);

    upMotorConfig = new SparkMaxConfig();
    
    upMotorConfig
    .smartCurrentLimit(40, 60)
    .idleMode(IdleMode.kBrake)
    .inverted(false);
    

    downMotorConfig = new SparkMaxConfig();

    downMotorConfig
    .smartCurrentLimit(40, 60)
    .idleMode(IdleMode.kBrake)
    .inverted(false)
    .follow(upMotor, false);


    upMotor.configure(upMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    downMotor.configure(downMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    
  }
  
  public void setVoltage() {
    upMotor.setVoltage(0); 
  }
  
  public void stopMotors() {
    upMotor.stopMotor();
  }

}
