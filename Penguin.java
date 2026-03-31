public class Penguin extends Animal {
    public Penguin(String name, int age, double mealSize) {
        super(name, age, mealSize);
        setMealSize(2.84 + age * 0.04);
    }

    @Override
    public String getMealName() {
        return "Fish";
    }

    @Override
    public String getClean(String animalName) {
        return "Cleaning " + animalName + "'s habitat: Replenishing ice and scrubbing walls.";
    }

    @Override
    public String getFoodDescription() {
        return "various kinds of fish";
    }
}
