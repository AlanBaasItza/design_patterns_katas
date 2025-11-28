public class Main {
    public static void main(String[] args) {
        Image img1 = new ProxyImage("http://example.com/image1.png");
        Image img2 = new ProxyImage("http://example.com/image2.png");
        Image img3 = new ProxyImage("http://example.com/image3.png");

        System.out.println("Aplicación cargada. Mostrando solo una imagen...\n");

        img2.display();
    }
}