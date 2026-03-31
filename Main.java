// Entry point for the Zoo Management System
public class Main {

    public static void main(String[] args) {
        // Input file paths passed from command line arguments
        String animalsFile = args[0];  // File containing animal data
        String peopleFile = args[1];   // File containing people data
        String foodsFile = args[2];    // File containing food data
        String commandsFile = args[3]; // File containing commands to execute
        String outputFile = args[4];   // File to store the output results

        // Creating an instance of the ZooManager to manage the zoo operations
        ZooManager manager = new ZooManager();

        // Managing animals using data from the provided file
        manager.animalManager(animalsFile);

        // Managing people using data from the provided file
        manager.peopleManager(peopleFile);

        // Managing food using data from the provided file
        manager.foodManager(foodsFile);

        // Executing commands from the provided file and storing the results in the output file
        manager.commandManager(commandsFile, outputFile);
    }
}
