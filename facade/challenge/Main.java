public class Main {
    public static void main(String[] args) {
        String email = "user@premium.com";
        String password = "1234";
        String movieId = "MOV-001";

        AuthService authService = new AuthService();
        SubscriptionService subscriptionService = new SubscriptionService();
        MovieService movieService = new MovieService();
        PlayerService playerService = new PlayerService();
        HistoryService historyService = new HistoryService();

        // Paso 1: autenticar
        if (!authService.authenticate(email, password)) {
            System.out.println("Error: credenciales inválidas.");
            return;
        }

        // Paso 2: verificar suscripción
        if (!subscriptionService.hasActiveSubscription(email)) {
            System.out.println("Error: suscripción no activa.");
            return;
        }

        // Paso 3: buscar película
        String movie = movieService.findMovie(movieId);
        if (movie == null) {
            System.out.println("Error: película no encontrada.");
            return;
        }

        // Paso 4: configurar reproductor
        playerService.configurePlayer(movie);

        // Paso 5: registrar historial
        historyService.registerView(email, movieId);

        // Paso 6: reproducir
        playerService.play();
    }
}