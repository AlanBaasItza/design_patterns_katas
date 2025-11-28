public class Main {
    public static void main(String[] args) {
        Order order1 = new OrderBuilder()
                .withMainDish("Hamburguesa")
                .withSideDish("Papas fritas")
                .withDrink("Coca Cola")
                .takeAway(true)
                .extraSauce(false)
                .withComments("Sin pepinillos")
                .build();

        Order order2 = new OrderBuilder()
                .withMainDish("Pizza")
                .withDrink("Agua")
                .withDessert("Helado")
                .extraSauce(true)
                .build();

        System.out.println(order1);
        System.out.println(order2);
    }
}