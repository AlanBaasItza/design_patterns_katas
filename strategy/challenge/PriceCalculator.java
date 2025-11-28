public class PriceCalculator {

    public double calculateTotal(double amount, String customerType) {
        double discount = 0.0;

        if ("REGULAR".equalsIgnoreCase(customerType)) {
            discount = amount * 0.05;
        } else if ("VIP".equalsIgnoreCase(customerType)) {
            discount = amount * 0.10;
        } else {
            discount = 0.0;
        }

        return amount - discount;
    }
}