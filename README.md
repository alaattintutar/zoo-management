<div align="center">
  
# 🦁 Zoo Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Abstraction](https://img.shields.io/badge/OOP-Inheritance%20%26%20Polymorphism-blue?style=for-the-badge)
![App](https://img.shields.io/badge/Simulation-Console-green?style=for-the-badge)

*An object-oriented Java ecosystem simulating animal habitats, visitors, and inventory logic.*

</div>

## 📌 Overview
The **Zoo Management System** is a dynamic simulation backend for managing real-world zoo logistics. Taking heavy advantage of deep inheritance and abstraction, it models distinct behaviors for various animals (Lions, Elephants, Penguins, Chimpanzees) and establishes rigorous security protocols between `Personnel` and generic `Visitors` regarding feeding and cleaning operations.

## ✨ Core Features
- 🐾 **Animal Ecosystem:** Complex inheritance from the abstract `Animal` class natively structures meal capacities, specific habitat cleaning requirements, and dynamic food consumption.
- 🧑‍💼 **Employee vs. Visitor Logic:** Solidly restricts unauthorized zoo interactions. Personnel can monitor and feed, while Visitors can only conduct sightseeing.
- 🥩 **Live Inventory Tracking:** Instantly validates and subtracts food stocks (Meat, Plant, Fish) according to precise portion calculations.
- 🗂️ **Automated Data Intake:** Decoupled `FileManager` natively streams `.txt` simulation parameters straight into active objects.

## ⚙️ Technical Highlights
- **Engine:** Pure Java using aggressive encapsulation to protect `id` and stock values.
- **HashMaps:** Rapid mapping mechanisms assigning Strings/Integers mapped securely to native polymorphic identities.
- **CLI Commands:** Gracefully parses sequential system commands (like `animal visitation`, `feed animal`) and logs real-time simulation output.

## 🚀 Getting Started
Clone and deploy the zoo simulation:

```bash
# Compile components
javac *.java

# Run utilizing the simulation configuration tables
java Main animals.txt people.txt foods.txt commands.txt output.txt
```
