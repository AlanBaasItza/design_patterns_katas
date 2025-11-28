public class PausedState implements PlayerState {

    @Override
    public void play(MusicPlayer player) {
        System.out.println("Reanudando reproducción...");
        player.setState(new PlayingState());
    }

    @Override
    public void pause(MusicPlayer player) {
        System.out.println("La reproducción ya está pausada.");
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("Deteniendo la reproducción.");
        player.setState(new StoppedState());
    }

    @Override
    public String getName() {
        return "PAUSED";
    }
}