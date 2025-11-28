# Proxy – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Evitar que las imágenes remotas se carguen **siempre** al instanciar el objeto.
- Permitir que la carga sea **perezosa (lazy)**: solo cuando realmente se necesita mostrar la imagen.
- Dejar abierta la posibilidad de añadir más comportamientos (por ejemplo, control de acceso).

Usa el patrón **Proxy** para controlar el acceso a la imagen real.

---

## Contexto

Estás construyendo un visor de imágenes que muestra **imágenes remotas** a partir de una URL.  
La clase actual `RemoteImage`:

- Simula la carga de una imagen de una URL (operación costosa).
- Carga la imagen **automáticamente** desde el constructor.
- No distingue entre “creación del objeto” y “momento en que realmente se muestra la imagen”.

El código cliente (`Main`):

- Crea varias `RemoteImage`.
- Aunque no se muestren todas, todas realizan su “carga pesada”.

Esto:

- Desperdicia recursos cuando no todas las imágenes se necesitan.
- Hace que la creación de la imagen sea costosa.
- Mezcla la lógica de acceso (mostrar imagen) con la de carga remota.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// RemoteImage.java (versión simplificada)
public class RemoteImage {

    private String url;

    public RemoteImage(String url) {
        this.url = url;
        loadFromUrl();
    }

    private void loadFromUrl() {
        System.out.println("Cargando imagen desde URL: " + url);
        // Simulación: aquí podría haber una operación pesada de red
        try {
            Thread.sleep(1000); // simular retardo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void display() {
        System.out.println("Mostrando imagen: " + url);
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        RemoteImage img1 = new RemoteImage("http://example.com/image1.png");
        RemoteImage img2 = new RemoteImage("http://example.com/image2.png");
        RemoteImage img3 = new RemoteImage("http://example.com/image3.png");

        System.out.println("Aplicación cargada. Mostrando solo una imagen...\n");

        img2.display();
    }
}
```

Observa que:

- Aunque solo se llama a `display()` sobre `img2`, las tres imágenes se cargan desde la URL en su constructor.

---

## Instrucciones de refactorización

1. **Identifica la interfaz común (Subject):**
   - Define una interfaz `Image` con al menos el método:
     ```java
     void display();
     ```

2. **Crea el objeto real (RealSubject):**
   - Convierte `RemoteImage` en `RealImage` (o crea una nueva clase) que implemente `Image`:
     - Debe hacer la **carga pesada** en `loadFromUrl()`.
     - Puede mantener la lógica actual de simulación de retardo.

3. **Crea el Proxy:**
   - Crea una clase `ProxyImage` que también implemente `Image` y que:
     - Almacene la `url`.
     - **No cargue** la imagen real en el constructor.
     - Contenga una referencia a `RealImage` (inicialmente `null`).
     - En `display()`, si la imagen real es `null`, la crea y la carga; luego delega la llamada a `realImage.display()`.

4. **Refactoriza `Main`:**
   - En lugar de usar `RemoteImage`, utiliza `ProxyImage`:
     ```java
     Image img1 = new ProxyImage("http://example.com/image1.png");
     Image img2 = new ProxyImage("http://example.com/image2.png");
     Image img3 = new ProxyImage("http://example.com/image3.png");

     // Carga real de la imagen solo cuando se llama a display()
     img2.display();
     ```

---

## Preguntas de reflexión

- ¿Qué pasa ahora cuando se crea un `ProxyImage`?  
  ¿Se realiza la carga pesada inmediatamente?
- ¿Cuándo se crea el `RealImage`?
- ¿Cómo podrías extender el Proxy para que:
  - Verifique permisos de usuario antes de mostrar la imagen?
  - Haga caching de imágenes ya cargadas?

---

## Tips de implementación

- Asegúrate de que tanto `RealImage` como `ProxyImage` implementen la **misma interfaz** (`Image`).
- Respeta el principio de **sustitución de Liskov**:
  - El cliente debería poder usar `RealImage` o `ProxyImage` indistintamente.
- Mantén el constructor del proxy **ligero**:
  - No debería hacer trabajo costoso.
- El método `display()` en el proxy es el lugar ideal para:
  - Inicializar `RealImage` (lazy loading).
  - Añadir logs, controles, etc.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).