public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer();

        System.out.println("Estado inicial: " + player.getState());

        player.play();
        System.out.println("Estado actual: " + player.getState());

        player.pause();
        System.out.println("Estado actual: " + player.getState());

        player.play();
        System.out.println("Estado actual: " + player.getState());

        player.stop();
        System.out.println("Estado actual: " + player.getState());

        player.stop();
        System.out.println("Estado actual: " + player.getState());
    }
}