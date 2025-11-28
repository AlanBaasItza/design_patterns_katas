public class Main {
    public static void main(String[] args) {
        // Café con leche
        Coffee coffee1 = new SimpleCoffee();
        coffee1 = new MilkDecorator(coffee1);

        // Café con leche y azúcar
        Coffee coffee2 = new SimpleCoffee();
        coffee2 = new MilkDecorator(coffee2);
        coffee2 = new SugarDecorator(coffee2);

        // Café con azúcar
        Coffee coffee3 = new SimpleCoffee();
        coffee3 = new SugarDecorator(coffee3);

        printCoffee(coffee1);
        printCoffee(coffee2);
        printCoffee(coffee3);
    }

    private static void printCoffee(Coffee coffee) {
        System.out.println(coffee.getDescription() + " - Precio: $" + coffee.getCost());
    }
}