public class Order {

    private final String mainDish;
    private final String sideDish;
    private final String drink;
    private final String dessert;
    private final boolean takeAway;
    private final boolean extraSauce;
    private final String comments;

    Order(String mainDish,
          String sideDish,
          String drink,
          String dessert,
          boolean takeAway,
          boolean extraSauce,
          String comments) {
        this.mainDish = mainDish;
        this.sideDish = sideDish;
        this.drink = drink;
        this.dessert = dessert;
        this.takeAway = takeAway;
        this.extraSauce = extraSauce;
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "Order{" +
                "mainDish='" + mainDish + '\'' +
                ", sideDish='" + sideDish + '\'' +
                ", drink='" + drink + '\'' +
                ", dessert='" + dessert + '\'' +
                ", takeAway=" + takeAway +
                ", extraSauce=" + extraSauce +
                ", comments='" + comments + '\'' +
                '}';
    }
}