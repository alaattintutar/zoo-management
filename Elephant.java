public class Elephant extends Animal {
    public Elephant(String name, int age, double mealSize) {
        super(name, age, mealSize);
        setMealSize(10 + ((age - 20) * 0.15));
    }

    @Override
    public String getMealName() {
        return "Plant";
    }

    @Override
    public String getClean(String animalName) {
        return "Cleaning " + getName() + "'s habitat: Washing the water area.";
    }

    @Override
    public String getFoodDescription() {
        return "assorted fruits and hay";
    }
}
