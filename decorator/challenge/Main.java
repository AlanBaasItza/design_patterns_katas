public class Main {
    public static void main(String[] args) {
        CoffeeOrder coffee1 = new CoffeeOrder(true, false);  // café con leche
        CoffeeOrder coffee2 = new CoffeeOrder(true, true);   // café con leche y azúcar
        CoffeeOrder coffee3 = new CoffeeOrder(false, true);  // café con azúcar

        printOrder(coffee1);
        printOrder(coffee2);
        printOrder(coffee3);
    }

    private static void printOrder(CoffeeOrder order) {
        System.out.println(order.getDescription() + " - Precio: $" + order.calculatePrice());
    }
}