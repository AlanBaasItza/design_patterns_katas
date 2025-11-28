public class MovieService {

    public String findMovie(String movieId) {
        System.out.println("Buscando película con id: " + movieId);
        // Simulación: siempre encuentra algo
        return "Película[" + movieId + "]";
    }
}