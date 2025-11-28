public class CoffeeOrder {

    private boolean withMilk;
    private boolean withSugar;

    public CoffeeOrder(boolean withMilk, boolean withSugar) {
        this.withMilk = withMilk;
        this.withSugar = withSugar;
    }

    public double calculatePrice() {
        double price = 5.0; // precio base del café

        if (withMilk) {
            price += 1.0;
        }

        if (withSugar) {
            price += 0.5;
        }

        return price;
    }

    public String getDescription() {
        String description = "Café";

        if (withMilk) {
            description += " con leche";
        }

        if (withSugar) {
            if (withMilk) {
                description += " y azúcar";
            } else {
                description += " con azúcar";
            }
        }

        return description;
    }
}