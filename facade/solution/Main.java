public class Main {
    public static void main(String[] args) {
        String email = "user@premium.com";
        String password = "1234";
        String movieId = "MOV-001";

        MovieStreamingFacade facade = new MovieStreamingFacade(
                new AuthService(),
                new SubscriptionService(),
                new MovieService(),
                new PlayerService(),
                new HistoryService()
        );

        facade.watchMovie(email, password, movieId);
    }
}