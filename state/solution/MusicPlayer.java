public class MusicPlayer {

    private PlayerState currentState;

    public MusicPlayer() {
        // Estado inicial
        this.currentState = new StoppedState();
    }

    public void setState(PlayerState state) {
        this.currentState = state;
    }

    public String getStateName() {
        return currentState.getName();
    }

    public void play() {
        currentState.play(this);
    }

    public void pause() {
        currentState.pause(this);
    }

    public void stop() {
        currentState.stop(this);
    }
}