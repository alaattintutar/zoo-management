import java.util.*;
public class ZooManager {

    // Maps to store animals, people, and food by their identifiers
    private final HashMap<String, Animal> animalsMap = new HashMap<>();
    private final HashMap<Integer, People>  peopleMap = new HashMap<>();
    private final HashMap<String, Food> foodsMap = new HashMap<>();

    // FileManager instance to handle file operations
    FileManager fileManager = new FileManager();

    // Output list to store logs or messages
    List<String> output = new ArrayList<>();

    // Initializes animal data from a file
    public void animalManager(String animalsFile) {
        output.add("***********************************");
        output.add("***Initializing Animal information***");
        for (String[] i : fileManager.readTxt(animalsFile)) {
            String animal = i[0];
            String animalName = i[1];
            int age = Integer.parseInt(i[2]);
            Animal newAnimal;

            // Creates a new animal object based on type
            switch (animal) {
                case "Lion":
                    newAnimal = new Lion(animalName, age, 0);
                    break;
                case "Elephant":
                    newAnimal = new Elephant(animalName, age, 0);
                    break;
                case "Penguin":
                    newAnimal = new Penguin(animalName, age, 0);
                    break;
                case "Chimpanzee":
                    newAnimal = new Chimpanzee(animalName, age, 0);
                    break;
                default:
                    System.out.println("Unknown animal: " + animal);
                    continue;
            }

            // Adds the animal to the map
            output.add("Added new " + animal + " with name " + animalName + " aged " + age + ".");
            animalsMap.put(animalName, newAnimal);
        }
    }

    // Initializes people data from a file
    public void peopleManager(String peopleFile) {
        output.add("***********************************");
        output.add("***Initializing Visitor and Personnel information***");
        for (String[] i : fileManager.readTxt(peopleFile)) {
            String people = i[0];
            String peopleName = i[1];
            int id = Integer.parseInt(i[2]);
            People newPerson;

            // Creates a person object based on type
            switch (people) {
                case "Personnel":
                    newPerson = new Personnel(peopleName, id);
                    break;
                case "Visitor":
                    newPerson = new Visitor(peopleName, id);
                    break;
                default:
                    System.out.println("Unknown people: " + people);
                    continue;
            }

            // Adds the person to the map
            output.add("Added new " + people + " with id " + id +" and name " + peopleName + ".");
            peopleMap.put(id, newPerson);
        }
    }

    // Initializes food stock data from a file
    public void foodManager(String foodFile) {
        output.add("***********************************");
        output.add("***Initializing Food Stock***");
        for (String[] i : fileManager.readTxt(foodFile)) {
            String food = i[0];
            double amount = Double.parseDouble(i[1]);
            Food newFood = new Food(food, amount);

            // Adds the food to the map
            output.add("There are " + String.format("%.3f", amount) + " kg of " + food + " in stock");
            foodsMap.put(food, newFood);
        }
    }

    // Processes commands related to feeding, visiting, or listing
    public void commandManager(String commandFile, String outputFile) {

        for (String[] i : fileManager.readTxt(commandFile)) {
            output.add("***********************************");
            output.add("***Processing new Command***");
            // Determine the operation
            switch (i[0].toLowerCase()) {
                case "list food stock":
                    output.add("Listing available Food Stock:");
                    for (Food j : foodsMap.values()) {
                        output.add(j.getName() + ": " + String.format("%.3f", j.getAmount()) + " kgs");
                    }
                    break;

                case "animal visitation":
                    try {
                        int personId = Integer.parseInt(i[1]);
                        String animalName = i[2];
                        if (!peopleMap.containsKey(personId)) {
                            output.add("Error: There are no visitors or personnel with the id " + i[1]);
                            break;
                        }
                        if (!animalsMap.containsKey(animalName)) {
                            People person = peopleMap.get(personId);
                            output.add(person.getName() + " attempts to clean " + i[2]);
                            output.add("Error: There are no animals with the name " + animalName + ".");
                            break;
                        }
                        People person = peopleMap.get(personId);
                        Animal animal = animalsMap.get(animalName);

                        // Person cleans or visits the animal
                        output.add(person.clean(person, animal));
                    }
                    catch (NumberFormatException e) {
                        output.add("Error processing command: " + i[0] +  "," + i[1] + "," + i[2] + ","  + i[3]);
                        output.add("Error:For input string: " + i[3]);
                        break;
                    }

                    break;

                case "feed animal":
                    try {
                        int id = Integer.parseInt(i[1]);
                        int port = Integer.parseInt(i[3]);
                        if (!peopleMap.containsKey(id)) {
                            output.add("Error: There are no visitors or personnel with the id " + i[1]);
                            break;
                        }
                        if (!animalsMap.containsKey(i[2])) {
                            People p = peopleMap.get(id);
                            output.add(p.getName() + " attempts to clean " + i[2]);
                            output.add("Error: There are no animals with the name " + i[2]);
                            break;
                        }

                        People p = peopleMap.get(id);
                        Animal a = animalsMap.get(i[2]);

                        // Person feed the animal if authorized
                        output.add(p.feed(p, a, foodsMap, port));
                        break;
                    }
                    catch (NumberFormatException e) {
                        output.add("Error processing command: " + i[0] +  "," + i[1] + "," + i[2] + ","  + i[3]);
                        output.add("Error:For input string: " + i[3]);
                        break;
                    }

                default:
                    output.add("Unknown command: " + i[0]);
            }
        }

        // Write output to file
        fileManager.writeToFile(outputFile, output);
    }
}


