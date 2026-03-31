public class Lion extends Animal {
    public Lion(String name, int age, double mealSize) {
        super(name, age, mealSize);
        setMealSize(4.75 + age * 0.05);
    }

    @Override
    public String getMealName() {
        return "Meat";
    }

    @Override
    public String getClean(String animalName) {
        return "Cleaning " + animalName + "'s habitat: Removing bones and refreshing sand.";
    }

    @Override
    public String getFoodDescription() {
        return "meat";
    }
}
