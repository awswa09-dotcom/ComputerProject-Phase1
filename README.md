# ComputerProject-Phase2

Computer Management System using Java and OOP.

A console-based Java application that simulates a computer and its hardware components. The user creates a computer by entering its CPU, RAM, and storage specifications, then manages it through a menu.

Phase 2 extends the Phase 1 system with hardware specialization, interfaces, and polymorphism. All Phase 1 features still work.

## Team Members

| Name | Student ID | Role |
|------|------------|------|
| Awwad Daghaghmeh | 247867 | Backend |
| Mohammed Imad Awwad | 257108 | Testing |
| Hamza Abu Rajab Al-Tamimi | 241118 | Documentation |

## UML Diagram

The UML class diagram for this phase is available here: [ComputerProjectUML_Phase2.pdf](ComputerProjectUML_Phase2.pdf)

## OOP Design Explanation

The OOP design explanation for this phase is available here: [OOPDesignExplanationPhase2.pdf](OOPDesignExplanationPhase2.pdf)

## Features

### Phase 1
- Create a computer with a name, CPU, RAM, and storage
- Power the computer on or off
- View the computer's full hardware specifications
- Display available RAM and used RAM
- Allocate and release RAM (only while the computer is powered on)
- Display available storage capacity
- Input validation for cores, clock speed, capacities, and menu choices

### Phase 2
- Choose the storage type (HDD or SSD) when creating the computer
- Read and write data on storage (HDD and SSD have different access times)
- Connect, disconnect, and display peripheral devices (Printer, Keyboard)
- Replace the storage or CPU, or upgrade the RAM (only while the computer is powered off)
- RAM is cleared when the computer shuts down
- Demonstrate polymorphism (menu option 16)

## Menu

```
1-)  Create a Computer
2-)  Power Computer (On, Off)
3-)  View computer's hardware specifications
4-)  Display available RAM
5-)  Display Used RAM
6-)  Allocate RAM, Release RAM
7-)  Display Available Storage Capacity
8-)  Read Data From Storage
9-)  Write Data To Storage
10-) Connect Peripheral
11-) Disconnect Peripheral
12-) Display Connected Devices
13-) Replace Storage
14-) Upgrade RAM
15-) Replace CPU
16-) Demonstrate Polymorphism
17-) Exit
```

## Project Structure

```
ComputerProject/
├── src/computerproject/
│   ├── ComputerProject.java   # Entry point (main method)
│   ├── MainScreen.java        # Console menu and user interaction
│   ├── Computer.java          # Computer class (components, power, devices, replacements)
│   ├── Cpu.java               # CPU model, cores, clock speed, registers
│   ├── RAM.java               # Total, used, and available memory
│   ├── Storage.java           # Abstract class for storage devices
│   ├── HDD.java               # Hard disk drive (extends Storage)
│   ├── SSD.java               # Solid state drive (extends Storage)
│   ├── Connectable.java       # Interface for peripheral devices
│   ├── Printer.java           # Peripheral device (implements Connectable)
│   └── Keyboard.java          # Peripheral device (implements Connectable)
├── nbproject/                 # NetBeans configuration
├── build.xml                  # Ant build file
├── manifest.mf
├── ComputerProjectUML_Phase2.pdf
└── OOPDesignExplanationPhase2.pdf
```

## Classes

| Class | Description |
|-------|-------------|
| `Computer` | Represents the computer. Holds a `Cpu`, `RAM`, `Storage`, and an `ArrayList<Connectable>` of connected devices, and tracks power status (on/off). Hardware can only be replaced while the computer is off. |
| `Cpu` | Stores the model, number of cores, clock speed, accumulator register, and program counter. Can reset registers and increment the program counter. |
| `RAM` | Manages total, used, and available memory. Supports allocating, releasing, and clearing memory with validation. |
| `Storage` *(abstract)* | Manages device name and total, used, and available capacity. Declares the abstract methods `ReadData()` and `WriteData()`. |
| `HDD` | Extends `Storage`. Slower access time (read 20 ms, write 30 ms per unit). |
| `SSD` | Extends `Storage`. Faster access time (read 2 ms, write 3 ms per unit). |
| `Connectable` *(interface)* | Defines `Connect()`, `Disconnect()`, and `getName()` for peripheral devices. |
| `Printer` | Peripheral device that implements `Connectable`. |
| `Keyboard` | Peripheral device that implements `Connectable`, with a wireless option. |

## OOP Concepts Used

- **Encapsulation:** All fields are private and are accessed through methods.
- **Inheritance:** `HDD` and `SSD` extend `Storage`.
- **Abstract Class:** `Storage` cannot be instantiated; each subclass implements `ReadData()` and `WriteData()`.
- **Interface:** `Printer` and `Keyboard` implement `Connectable`.
- **Polymorphism:** `Computer` works with the `Storage` type and an `ArrayList<Connectable>`, so the same method call behaves differently for each object.
