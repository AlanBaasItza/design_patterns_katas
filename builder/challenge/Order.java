public class Order {

    private String mainDish;
    private String sideDish;
    private String drink;
    private String dessert;
    private boolean takeAway;
    private boolean extraSauce;
    private String comments;

    public Order(String mainDish,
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