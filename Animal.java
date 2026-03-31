import java.util.HashMap;

public abstract class Animal {
    private final String name;
    private int age;
    private String mealName;
    private double mealSize;

    public Animal(String name, int age, double mealSize) {
        this.name = name;
        this.age = age;
        this.mealSize = mealSize;
    }

    public String getName() {
        return name;
    }

    public abstract String getMealName();

    public void setMealName(String name) {
        this.mealName = name;
    }

    public double getMealSize() {
        return mealSize;
    }

    public void setMealSize(double mealSize) {
        this.mealSize = mealSize;
    }

    public abstract String getClean(String animalName);

    public Boolean controlFood(Animal animal, HashMap<String, Food> foodsMap, int serving) {
        Food food = foodsMap.get(animal.getMealName());
        double meal = food.getAmount();
        if (animal.getMealSize() * serving > meal) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public String getFeed(Animal animal, HashMap<String, Food> foodsMap, int serving) {
        Food food = foodsMap.get(animal.getMealName());
        double meal = food.getAmount();
        double servedFood = animal.getMealSize() * serving;
        food.setAmount(meal - servedFood);
        return animal.getName() + " has been given " + String.format("%.3f", servedFood) + " kgs of " + getFoodDescription();
    }

    public abstract String getFoodDescription();
}
