public class PriceCalculator {

    private DiscountStrategy discountStrategy;

    public PriceCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double amount) {
        double discount = discountStrategy.applyDiscount(amount);
        return amount - discount;
    }

    // Opcional: permitir cambiar la estrategia en tiempo de ejecución
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
}