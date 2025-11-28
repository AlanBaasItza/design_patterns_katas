public class Main {
    public static void main(String[] args) {
        DiscountStrategy regularStrategy = new RegularDiscountStrategy();
        DiscountStrategy vipStrategy = new VipDiscountStrategy();
        DiscountStrategy noDiscountStrategy = new NoDiscountStrategy();

        PriceCalculator regularCalculator = new PriceCalculator(regularStrategy);
        PriceCalculator vipCalculator = new PriceCalculator(vipStrategy);
        PriceCalculator otherCalculator = new PriceCalculator(noDiscountStrategy);

        double regularTotal = regularCalculator.calculateTotal(100.0);
        double vipTotal = vipCalculator.calculateTotal(100.0);
        double otherTotal = otherCalculator.calculateTotal(100.0);

        System.out.println("Total para cliente REGULAR: " + regularTotal);
        System.out.println("Total para cliente VIP: " + vipTotal);
        System.out.println("Total para otro tipo de cliente: " + otherTotal);
    }
}