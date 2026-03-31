import java.util.HashMap;

public class Chimpanzee extends Animal {
    private String mealName = "Meat";

    public Chimpanzee(String name, int age, double mealSize) {
        super(name, age, mealSize);
        setMealSize(3 + (0.0125 * (age - 10)));
    }

    @Override
    public String getMealName() {
        return mealName;
    }

    @Override
    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    @Override
    public String getClean(String animalName) {
        return "Cleaning " + getName() + "'s habitat: Sweeping the enclosure and replacing branches.";
    }

    @Override
    public String getFoodDescription() {
        return "";
    }

    @Override
    public Boolean controlFood(Animal animal, HashMap<String, Food> foodsMap, int serving) {
        Food food1 = foodsMap.get("Meat");
        Food food2 = foodsMap.get("Plant");
        double meal1 = food1.getAmount();
        double meal2 = food2.getAmount();
        if (animal.getMealSize() * serving > meal1) {
            animal.setMealName("Meat");
            return Boolean.FALSE;
        } else if (animal.getMealSize() * serving > meal2) {
            animal.setMealName("Plant");
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    @Override
    public String getFeed(Animal animal, HashMap<String, Food> foodsMap, int serving) {
        Food food1 = foodsMap.get("Meat");
        Food food2 = foodsMap.get("Plant");
        double meal1 = food1.getAmount();
        double meal2 = food2.getAmount();
        double servedFood = animal.getMealSize() * serving;
        food1.setAmount(meal1 - servedFood);
        food2.setAmount(meal2 - servedFood);
        return animal.getName() + " has been given " + String.format("%.3f", servedFood) +
                " kgs of meat and " + String.format("%.3f", servedFood) + " kgs of leaves";
    }
}
