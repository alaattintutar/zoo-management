# Zoo Management System

## Overview
The **Zoo Management System** is a Java-based application designed to manage the operations of a simplified zoo environment. It handles animal populations, employee and visitor access, and food stock tracking.

## Features
- **Animal Management:** Add, track, and interact with various animal species (Lion, Elephant, Penguin, Chimpanzee). Each animal has specific dietary rules and cleaning procedures.
- **People Roles:** Distinguishes between `Personnel` (who have the authority to feed and clean animals based on specific logic) and `Visitors` (who can only visit the animals).
- **Food Stock Control:** Keep track of the zoo's food supply, differentiating between Meat, Plant, and Fish.
- **Command Handling:** Reads simulation commands from external text files and parses tasks like registering visitors, cleaning habitats, and feeding animals based on portion availability.

## Technical Architecture
This project follows Object-Oriented Programming (OOP) principles to provide a clean and robust architecture:
*   **Abstraction & Inheritance:** Subclasses (`Lion`, `Elephant`, `Penguin`, `Personnel`, `Visitor`) inherit and implement behaviors from their abstract parent classes (`Animal`, `People`).
*   **Encapsulation:** Object states (id, name, amount) are managed gracefully and safely updated through specific behavior routines.
*   **File I/O:** Decoupled `FileManager` class purely handles data persistence and retrieval through `.txt` structures.

## Usage
The program expects text file parameters to be provided through command line arguments in this exact sequence:
1. `animalsFile.txt`
2. `peopleFile.txt`
3. `foodsFile.txt`
4. `commandsFile.txt`
5. `output.txt` (the target file to save execution results)

**(Make sure you successfully pass these arguments in your IDE run configuration or command line.)**
