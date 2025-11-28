public class MusicPlayer {

    private String state = "STOPPED";

    public void play() {
        if ("STOPPED".equals(state)) {
            System.out.println("Iniciando reproducción de la canción...");
            state = "PLAYING";
        } else if ("PAUSED".equals(state)) {
            System.out.println("Reanudando reproducción...");
            state = "PLAYING";
        } else if ("PLAYING".equals(state)) {
            System.out.println("La canción ya se está reproduciendo.");
        }
    }

    public void pause() {
        if ("PLAYING".equals(state)) {
            System.out.println("Pausando la reproducción.");
            state = "PAUSED";
        } else if ("STOPPED".equals(state)) {
            System.out.println("No se puede pausar. El reproductor está detenido.");
        } else if ("PAUSED".equals(state)) {
            System.out.println("La reproducción ya está pausada.");
        }
    }

    public void stop() {
        if ("PLAYING".equals(state) || "PAUSED".equals(state)) {
            System.out.println("Deteniendo la reproducción.");
            state = "STOPPED";
        } else if ("STOPPED".equals(state)) {
            System.out.println("El reproductor ya está detenido.");
        }
    }

    public String getState() {
        return state;
    }
}