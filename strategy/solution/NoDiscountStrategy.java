public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public double applyDiscount(double amount) {
        return 0.0;
    }
}