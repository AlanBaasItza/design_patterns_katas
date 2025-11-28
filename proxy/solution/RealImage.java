public class RealImage implements Image {

    private String url;

    public RealImage(String url) {
        this.url = url;
        loadFromUrl();
    }

    private void loadFromUrl() {
        System.out.println("Cargando imagen desde URL: " + url);
        // Simulación: operación pesada de red
        try {
            Thread.sleep(1000); // simular retardo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void display() {
        System.out.println("Mostrando imagen: " + url);
    }
}