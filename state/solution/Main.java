public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer();

        System.out.println("Estado inicial: " + player.getStateName());

        player.play();
        System.out.println("Estado actual: " + player.getStateName());

        player.pause();
        System.out.println("Estado actual: " + player.getStateName());

        player.play();
        System.out.println("Estado actual: " + player.getStateName());

        player.stop();
        System.out.println("Estado actual: " + player.getStateName());

        player.stop();
        System.out.println("Estado actual: " + player.getStateName());
    }
}