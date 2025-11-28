public class OrderBuilder {

    private String mainDish;
    private String sideDish;
    private String drink;
    private String dessert;
    private boolean takeAway;
    private boolean extraSauce;
    private String comments;

    public OrderBuilder withMainDish(String mainDish) {
        this.mainDish = mainDish;
        return this;
    }

    public OrderBuilder withSideDish(String sideDish) {
        this.sideDish = sideDish;
        return this;
    }

    public OrderBuilder withDrink(String drink) {
        this.drink = drink;
        return this;
    }

    public OrderBuilder withDessert(String dessert) {
        this.dessert = dessert;
        return this;
    }

    public OrderBuilder takeAway(boolean takeAway) {
        this.takeAway = takeAway;
        return this;
    }

    public OrderBuilder extraSauce(boolean extraSauce) {
        this.extraSauce = extraSauce;
        return this;
    }

    public OrderBuilder withComments(String comments) {
        this.comments = comments;
        return this;
    }

    public Order build() {
        // Aquí podrías validar campos obligatorios, por ejemplo:
        if (mainDish == null || mainDish.isEmpty()) {
            throw new IllegalStateException("mainDish is required");
        }

        return new Order(
                mainDish,
                sideDish,
                drink,
                dessert,
                takeAway,
                extraSauce,
                comments
        );
    }
}