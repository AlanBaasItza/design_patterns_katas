# Proxy – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo la interfaz `Image` como **Subject** común.
2. Se creó la clase `RealImage` (antes `RemoteImage`) como **RealSubject**:
   - Encargada de la carga pesada desde la URL.
3. Se creó la clase `ProxyImage` como **Proxy**:
   - Mantiene la URL.
   - Retrasa la creación de `RealImage` hasta que se llama a `display()`.
   - Implementa **lazy loading** de la imagen.
4. `Main` ahora:
   - Usa objetos de tipo `Image`.
   - Solo provoca la carga real de la imagen cuando llama a `display()`.

---

## Nueva estructura de clases

```text
Image           (interface)
  ↑
  ├── RealImage  (RealSubject - carga real de la imagen)
  └── ProxyImage (Proxy - controla el acceso, lazy loading)
```

---

## Ejemplo de uso del Proxy

El código cliente (`Main`) se ve así:

```java
public class Main {
    public static void main(String[] args) {
        Image img1 = new ProxyImage("http://example.com/image1.png");
        Image img2 = new ProxyImage("http://example.com/image2.png");
        Image img3 = new ProxyImage("http://example.com/image3.png");

        System.out.println("Aplicación cargada. Mostrando solo una imagen...\n");

        img2.display();
    }
}
```

- Cuando se crean `img1`, `img2` e `img3`, **no se realiza** la carga pesada.
- Solo cuando se ejecuta `img2.display()`:
  - El proxy crea internamente un `RealImage`.
  - Se simula la carga desde la URL.
  - Se muestra la imagen.

---

## Salida esperada del programa

Una posible ejecución:

```text
Aplicación cargada. Mostrando solo una imagen...

Cargando imagen desde URL: http://example.com/image2.png
Mostrando imagen: http://example.com/image2.png
```

Observa que **solo se carga la imagen 2**, a pesar de que se crearon tres `ProxyImage`.  
En la versión original del challenge, las tres imágenes se cargaban al construirse.

---

## Cómo extender la funcionalidad

Al tener un proxy, puedes fácilmente añadir más comportamientos sin cambiar el código del cliente:

### 1. Control de acceso

Podrías crear un `SecureProxyImage` que:

- Verifique si el usuario tiene permisos para ver la imagen.
- Lance una excepción o imprima un mensaje si no tiene acceso.

Ejemplo (idea):

```java
public class SecureProxyImage implements Image {

    private String url;
    private RealImage realImage;
    private boolean hasPermission;

    public SecureProxyImage(String url, boolean hasPermission) {
        this.url = url;
        this.hasPermission = hasPermission;
    }

    @Override
    public void display() {
        if (!hasPermission) {
            System.out.println("Acceso denegado a la imagen: " + url);
            return;
        }

        if (realImage == null) {
            realImage = new RealImage(url);
        }
        realImage.display();
    }
}
```

### 2. Cache

Podrías mantener un mapa de URLs a `RealImage` ya cargadas y reutilizarlas.

---

## Lecciones clave

- El patrón Proxy permite controlar el acceso a un objeto sin cambiar su interfaz pública.
- Es muy útil para:
  - Lazy loading de recursos costosos.
  - Seguridad y control de acceso.
  - Cache, logging o monitoreo transversal.
- El cliente no necesita saber si se está comunicando con un objeto real o un proxy, solo depende de la **interfaz** (`Image`).