import java.util.HashMap;

abstract class People {
    // Fields for storing name and ID of the person
    private final String name;
    private final int id;

    // Constructor to initialize a person with name and ID
    public People(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Getter method for the person's name
    public String getName() {
        return name;
    }

    // Getter method for the person's ID
    public int getId() {
        return id;
    }
    //Abstract method to clean the animal
    public abstract String clean(People person, Animal animal);

    //Abstract method to feed the animal
    public abstract String feed(People person, Animal animal, HashMap<String, Food> foodsMap, int port);
}

// Subclass representing personnel
class Personnel extends People {
    // Constructor that calls the superclass constructor
    public Personnel(String name, int id) {
        super(name, id);
    }

    // Allows personnel to clean an animal's habitat
    @Override
    public String clean(People person, Animal animal) {
        return person.getName() + " attempts to clean " + animal.getName() + "'s habitat.\n" +
                person.getName() + " started cleaning " + animal.getName() + "'s habitat.\n" +
                animal.getClean(animal.getName());
    }

    // Allows personnel to feed an animal, if enough food is available.
    @Override
    public String feed(People person, Animal animal, HashMap<String, Food> foodsMap, int port) {

        // Checks the food availability
        if (animal.controlFood(animal, foodsMap, port)) {
            return person.getName() + " attempts to feed " + animal.getName() +
                    ".\n" + animal.getFeed(animal, foodsMap, port);
        } else {
            return person.getName() + " attempts to feed " + animal.getName() +
                    ".\nError: Not enough " + animal.getMealName();
        }
    }
}

// Subclass representing a visitor
class Visitor extends People {
    // Constructor that calls the superclass constructor
    public Visitor(String name, int id) {
        super(name, id);
    }

    // Visitors are not allowed to clean habitats; they can only visit
    @Override
    public String clean(People person, Animal animal) {
        return person.getName() + " tried to register for a visit to " + animal.getName() + ".\n" +
                person.getName() + " successfully visited " + animal.getName() + ".";
    }

    // Visitors are not authorized to feed animals
    @Override
    public String feed(People person, Animal animal, HashMap<String, Food> foodsMap, int port) {
        return person.getName() + " tried to feed " + animal.getName() +
            ".\nError: Visitors do not have the authority to feed animals.";
    }
}
