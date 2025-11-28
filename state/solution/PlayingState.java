public class PlayingState implements PlayerState {

    @Override
    public void play(MusicPlayer player) {
        System.out.println("La canción ya se está reproduciendo.");
    }

    @Override
    public void pause(MusicPlayer player) {
        System.out.println("Pausando la reproducción.");
        player.setState(new PausedState());
    }

    @Override
    public void stop(MusicPlayer player) {
        System.out.println("Deteniendo la reproducción.");
        player.setState(new StoppedState());
    }

    @Override
    public String getName() {
        return "PLAYING";
    }
}