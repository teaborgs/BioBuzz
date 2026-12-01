# BioBuzz

**TEA-BORGS | FTC Robotics | 2026–2027 Season**


The project contains the robot's software architecture, drivetrain and localization systems, mechanism controllers, sensor integrations, and autonomous and teleoperated control code.

## Overview

The codebase is built around the following components:

- **Drivetrain:** Mecanum drive system.
- **Localization:** goBILDA Pinpoint odometry.
- **Motion Planning:** Road Runner 1.0.
- **Vision:** Limelight integration.
- **Control:** Custom TeleOp and autonomous OpModes.
- **Mechanisms:** Modular subsystems for intake, outtake, transfer, lift, turret, and other robot mechanisms.

## Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java |
| Robotics Framework | FTC SDK 11.1.0 |
| Motion Planning | Road Runner 1.0 |
| Localization Hardware | goBILDA Pinpoint |
| Dashboard | FTC Dashboard |
| IDE | Android Studio |
| Build System | Gradle |

## Project Structure

```text
BioBuzz/
├── FtcRobotController/
├── TeamCode/
│   └── src/main/java/org/firstinspires/ftc/teamcode/
│       ├── systems/
│       ├── testing/
│       ├── tuning/
│       ├── messages/
│       ├── MecanumDrive.java
│       ├── PinpointDrive.java
│       ├── PinpointLocalizer.java
│       ├── RobotHardware.java
│       ├── BaseOpMode.java
│       └── ...
├── build.gradle
├── settings.gradle
└── README.md
```

### Main Packages

- `systems/` – Robot mechanism controllers and subsystem implementations.
- `testing/` – Hardware tests, mechanism tests, and experimental OpModes.
- `tuning/` – Road Runner tuning and localization utilities.
- `messages/` – Data structures used for telemetry and drive communication.

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/teaborgs/BioBuzz.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle to synchronize the project and download the required dependencies.
4. Connect your Control Hub or configure an FTC-compatible development environment.
5. Verify the robot hardware configuration before deploying.

## Hardware Configuration

The project uses a goBILDA Pinpoint device for localization.

Make sure the following configuration matches the software:

- The Pinpoint device is configured with the hardware name `pinpoint`.
- The odometry pods are connected to the correct Pinpoint ports.
- Drive motors and other hardware devices use the names expected by their respective hardware classes.

Hardware configuration and localization parameters should be verified before running the robot.

## Development

The codebase is organized into modular subsystems to simplify development, testing, and maintenance.

Road Runner provides trajectory generation and motion control, while the Pinpoint localizer supplies odometry data to the drivetrain.

Testing and tuning OpModes are available in their respective packages.

## Team

**TEA-BORGS**  
Colegiul Național Tudor Vladimirescu  
Târgu Jiu, Romania

Developed for the **FIRST Tech Challenge 2026–2027 season**.

---

*Built by TEA-BORGS.*
