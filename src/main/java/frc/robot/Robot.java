// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import com.ctre.phoenix6.HootAutoReplay;

import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

public class Robot extends TimedRobot {
    private Command m_autonomousCommand;

    private final RobotContainer m_robotContainer;

    /* log and replay timestamp and joystick data */
    private final HootAutoReplay m_timeAndJoystickReplay = new HootAutoReplay()
        .withTimestampReplay()
        .withJoystickReplay();

    public Robot() {
        m_robotContainer = new RobotContainer();
    }

    @Override
    public void robotInit() {
        String sha = "Unknown";
        String subject = "";
        String status = "Unknown";
        try (var resource = Robot.class.getResourceAsStream("/frc-robot-build.txt")) {
            if (resource != null) {
                var reader = new BufferedReader(new InputStreamReader(resource, StandardCharsets.UTF_8));
                String builtSha = reader.readLine();
                String builtSubject = reader.readLine();
                String builtStatus = reader.readLine();
                if (builtSha != null && builtSubject != null && builtStatus != null) {
                    sha = builtSha;
                    subject = builtSubject;
                    status = builtStatus;
                }
            }
        } catch (IOException exception) {
            System.err.println("Could not read robot build information: " + exception.getMessage());
        }

        var buildTable = NetworkTableInstance.getDefault().getTable("Robot Build");
        buildTable.getEntry("Commit SHA").setString(sha);
        buildTable.getEntry("Commit subject").setString(subject);
        buildTable.getEntry("Source status").setString(status);
        System.out.printf("Robot build %s [%s] %s%n", sha, status, subject);
    }

    @Override
    public void robotPeriodic() {
        m_timeAndJoystickReplay.update();
        CommandScheduler.getInstance().run(); 
    }

    @Override
    public void disabledInit() {}

    @Override
    public void disabledPeriodic() {}

    @Override
    public void disabledExit() {}

    @Override
    public void autonomousInit() {
        m_autonomousCommand = m_robotContainer.getAutonomousCommand();

        if (m_autonomousCommand != null) {
            CommandScheduler.getInstance().schedule(m_autonomousCommand);
        }
    }

    @Override
    public void autonomousPeriodic() {}

    @Override
    public void autonomousExit() {}

    @Override
    public void teleopInit() {
        if (m_autonomousCommand != null) {
            CommandScheduler.getInstance().cancel(m_autonomousCommand);
        }
    }

    @Override
    public void teleopPeriodic() {}

    @Override
    public void teleopExit() {}

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {}

    @Override
    public void testExit() {}

    @Override
    public void simulationPeriodic() {}
}
