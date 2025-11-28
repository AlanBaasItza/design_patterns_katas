public class Main {
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();

        double regularTotal = calculator.calculateTotal(100.0, "REGULAR");
        double vipTotal = calculator.calculateTotal(100.0, "VIP");
        double otherTotal = calculator.calculateTotal(100.0, "OTHER");

        System.out.println("Total para cliente REGULAR: " + regularTotal);
        System.out.println("Total para cliente VIP: " + vipTotal);
        System.out.println("Total para otro tipo de cliente: " + otherTotal);
    }
}