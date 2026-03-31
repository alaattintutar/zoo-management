public class Food {
    // Name of the food
    private String name;

    // Amount of food in kilograms
    private double amount;

    // Constructor to initialize food with a name and amount
    public Food(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    // Default constructor
    public Food() {}

    // Getter method for the food name
    public String getName() {
        return name;
    }

    // Getter method for the food amount
    public double getAmount() {
        return amount;
    }

    // Setter method to update the food amount
    public void setAmount(double amount) {
        this.amount = amount;
    }
}
