public class Main {
    public static void main(String[] args) {
        RemoteImage img1 = new RemoteImage("http://example.com/image1.png");
        RemoteImage img2 = new RemoteImage("http://example.com/image2.png");
        RemoteImage img3 = new RemoteImage("http://example.com/image3.png");

        System.out.println("Aplicación cargada. Mostrando solo una imagen...\n");

        img2.display();
    }
}