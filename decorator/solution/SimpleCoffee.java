public class SimpleCoffee implements Coffee {

    @Override
    public double getCost() {
        return 5.0; // precio base del café simple
    }

    @Override
    public String getDescription() {
        return "Café simple";
    }
}