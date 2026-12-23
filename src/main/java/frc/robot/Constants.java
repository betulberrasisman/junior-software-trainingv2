// Copyright (c) 2025-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by an MIT-style
// license that can be found in the LICENSE file at
// the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Meters;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always
 * "real" when running on a roboRIO. Change
 * the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
    public static final Mode simMode = Mode.SIM;
    public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;
    public static final int PDH_ID = 1;
    public static final boolean tuningMode = true;

    public static class LedConstants {
        public static final int kLedPort = 0;
        public static final int kLedLength = 20;
        public static final Distance kLedSpacing = Meters.of(0.02);
    }

    public static class IntakeConstants {

        public static final int rollerMotorID = 0;
        public static final int openerMotorID = 3;
        public static final int secondOpenerMotorID = 7;

        public static final double intakeOpenPosition = 85;
        public static final double intakeClosedPosition = -34;

        public static final double intakingVoltage = -7.0;

        public static double openerGearRatio = (112.0 / 14.0) * (23.0 / 13.0);

        public static final double openerKp = 0.002;
    public static final double openerKi = 0.0;
    public static final double openerKd = 0.0;

    public static final double openerMaxOutput = 0.15;

    // Roller PID - initial values
    public static final double rollerKp = 0.0001;
    public static final double rollerKi = 0.0;
    public static final double rollerKd = 0.0;

    }

    public static enum Mode {
        /** Running on a real robot. */
        REAL,

        /** Running a physics simulator. */
        SIM,

        /** Replaying from a log file. */
        REPLAY
    }

}