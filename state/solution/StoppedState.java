public class StoppedState implements PlayerState {

    @Override
    public void play(MusicPlayer player) {
        System.out.println("Iniciando reproducción de la canción...");
        player.setState(new PlayingState());
    }

    @Override
    public void pause(MusicPlayer player) {
        System.out.println("No se puede pausar. El reproductor está detenido.");
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("El reproductor ya está detenido.");
    }

    @Override
    public String getName() {
        return "STOPPED";
    }
}