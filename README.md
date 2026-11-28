# ComputerProject-Phase1

Computer Management System using Java and OOP.

A console-based Java application that simulates a computer and its hardware components. The user creates a computer by entering its CPU, RAM, and storage specifications, then manages it through a menu.

## Team Members

| Name | Student ID | Role |
|------|------------|------|
| Awwad Daghaghmeh | 247867 | Backend |
| Mohammed Imad Awwad | 257108 | Testing |
| Hamza Abu Rajab Al-Tamimi | 241118 | Documentation |

## UML Diagram

The UML class diagram for this phase is available here: [ComputerProjectUML_Phase1.pdf](ComputerProjectUML_Phase1.pdf)

## Features

- Create a computer with a name, CPU, RAM, and storage
- Power the computer on or off
- View the computer's full hardware specifications
- Display available RAM and used RAM
- Allocate and release RAM (only while the computer is powered on)
- Display available storage capacity
- Input validation for cores, clock speed, capacities, and menu choices

## Project Structure

```
ComputerProject/
├── src/computerproject/
│   ├── ComputerProject.java   # Entry point (main method)
│   ├── MainScreen.java        # Console menu and user interaction
│   ├── Computer.java          # Computer class (name, power status, components)
│   ├── Cpu.java               # CPU model, cores, clock speed, registers
│   ├── RAM.java               # Total, used, and available memory
│   └── Storage.java           # Device name, total, used, and available space
├── nbproject/                 # NetBeans configuration
├── build.xml                  # Ant build file
├── manifest.mf
└── ComputerProjectUML_Phase1.pdf
```

## Classes

| Class | Description |
|-------|-------------|
| `Computer` | Represents the computer. Holds a `Cpu`, `RAM`, and `Storage`, and tracks power status (on/off). |
| `Cpu` | Stores the model, number of cores, clock speed, accumulator register, and program counter. Can reset registers and increment the program counter. |
| `RAM` | Manages total, used, and available memory. Supports allocating and releasing memory with validation. |
| `Storage` | Manages device name and total, used, and available capacity. Supports
