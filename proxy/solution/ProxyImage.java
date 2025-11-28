public class ProxyImage implements Image {

    private String url;
    private RealImage realImage;

    public ProxyImage(String url) {
        this.url = url;
    }

    @Override
    public void display() {
        if (realImage == null) {
            // Lazy initialization: solo se crea y carga cuando se necesita
            realImage = new RealImage(url);
        }
        realImage.display();
    }
}