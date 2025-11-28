public class Main {
    public static void main(String[] args) {
        Order order1 = new Order(
                "Hamburguesa",
                "Papas fritas",
                "Coca Cola",
                null,
                true,
                false,
                "Sin pepinillos"
        );

        Order order2 = new Order(
                "Pizza",
                null,
                "Agua",
                "Helado",
                false,
                true,
                null
        );

        System.out.println(order1);
        System.out.println(order2);
    }
}