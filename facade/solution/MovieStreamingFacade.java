public class MovieStreamingFacade {

    private final AuthService authService;
    private final SubscriptionService subscriptionService;
    private final MovieService movieService;
    private final PlayerService playerService;
    private final HistoryService historyService;

    public MovieStreamingFacade(AuthService authService,
                                SubscriptionService subscriptionService,
                                MovieService movieService,
                                PlayerService playerService,
                                HistoryService historyService) {
        this.authService = authService;
        this.subscriptionService = subscriptionService;
        this.movieService = movieService;
        this.playerService = playerService;
        this.historyService = historyService;
    }

    public void watchMovie(String email, String password, String movieId) {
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