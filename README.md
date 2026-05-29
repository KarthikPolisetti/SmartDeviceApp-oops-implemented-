# OOP Concepts Projects

This repository contains small Java projects demonstrating object-oriented programming concepts such as encapsulation, interfaces, class design, and abstraction.

## Projects Included

- `SmartHomeApp/`
  - A simple smart home simulation with device monitoring and notification channels.
  - Demonstrates: classes, constructors, validation, interfaces, and runtime behavior.

- `collectionFrameworks/`
  - Java code related to collection framework usage and examples.

- `oopsProjects/`
  - Additional object-oriented programming examples in Java.

## SmartHomeApp Overview

The `SmartHomeApp` project includes:

- `SmartDevice` - represents a smart home device with a name and battery level.
- `NotificationChannel` - interface for alert delivery channels.
- `EmailAlert` and `SmsAlert` - implementations that print simulated notifications.
- `AutomationEngine` - checks device battery levels and triggers alerts if the level is critically low.

### Key Concepts

- Interface implementation
- Data validation in constructors
- Separation of concerns between monitoring and notification
- Simple runtime alerts based on device state

## How to Run

1. Open the repository in your Java IDE or terminal.
2. Navigate to the `SmartHomeApp` directory.
3. Compile the code:
   ```bash
   javac SmartHomeApp.java NotificationChannel.java
   ```
4. Run the app:
   ```bash
   java SmartHomeApp.SmartHomeApp
   ```

## Notes

- The current sample creates a smoke detector and a door lock.
- Only the smoke detector triggers an alert because its battery level is below the safety threshold.
- This repository is intended for learning and experimenting with Java OOP principles.
