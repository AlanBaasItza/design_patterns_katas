# Facade – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Evitar que el código cliente conozca y coordine demasiadas clases del subsistema.
- Reducir el acoplamiento entre el cliente y los servicios de autenticación, suscripción, películas, reproductor y registro.
- Proporcionar una **interfaz simple** para reproducir una película.

Usa el patrón **Facade** para encapsular la complejidad de los servicios involucrados en la reproducción de una película.

---

## Contexto

Estás desarrollando una plataforma de streaming.  
Cuando el usuario quiere reproducir una película:

1. Debes **autenticar** al usuario.
2. Debes verificar si tiene una **suscripción activa**.
3. Debes buscar la **película** solicitada.
4. Debes **configurar el reproductor** con la película.
5. Debes **registrar** que el usuario empezó a verla.

La implementación actual en `Main`:

- Crea instancias de todos los servicios.
- Llama a cada uno en el orden correcto.
- Maneja directamente mensajes de error y validaciones.

Esto produce un `Main` con mucho conocimiento de detalles de implementación y una secuencia de pasos que probablemente se repetirá en otros puntos del sistema (por ejemplo, al “reproducir un episodio de serie”, “ver trailer”, etc.).

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// AuthService.java
public class AuthService {

    public boolean authenticate(String email, String password) {
        System.out.println("Autenticando usuario: " + email);
        // Simulación de autenticación
        return email != null && !email.isEmpty() && password != null && !password.isEmpty();
    }
}
```

```java
// SubscriptionService.java
public class SubscriptionService {

    public boolean hasActiveSubscription(String email) {
        System.out.println("Verificando suscripción para: " + email);
        // Simulación de validación de suscripción
        return email.endsWith("@premium.com");
    }
}
```

```java
// MovieService.java
public class MovieService {

    public String findMovie(String movieId) {
        System.out.println("Buscando película con id: " + movieId);
        // Simulación: siempre encuentra algo
        return "Película[" + movieId + "]";
    }
}
```

```java
// PlayerService.java
public class PlayerService {

    public void configurePlayer(String movie) {
        System.out.println("Configurando reproductor para: " + movie);
    }

    public void play() {
        System.out.println("Reproduciendo película...");
    }
}
```

```java
// HistoryService.java
public class HistoryService {

    public void registerView(String email, String movieId) {
        System.out.println("Registrando visualización de '" + movieId + "' para usuario: " + email);
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        String email = "user@premium.com";
        String password = "1234";
        String movieId = "MOV-001";

        AuthService authService = new AuthService();
        SubscriptionService subscriptionService = new SubscriptionService();
        MovieService movieService = new MovieService();
        PlayerService playerService = new PlayerService();
        HistoryService historyService = new HistoryService();

        // Paso 1: autenticar
        if (!authService.authenticate(email, password)) {
            System.out.println("Error: credenciales inválidas.");
            return;
        }

        // Paso 2: verificar suscripción
        if (!subscriptionService.hasActiveSubscription(email)) {
            System.out.println("Error: suscripción no activa.");
            return;
        }

        // Paso 3: buscar película
        String movie = movieService.findMovie(movieId);
        if (movie == null) {
            System.out.println("Error: película no encontrada.");
            return;
        }

        // Paso 4: configurar reproductor
        playerService.configurePlayer(movie);

        // Paso 5: registrar historial
        historyService.registerView(email, movieId);

        // Paso 6: reproducir
        playerService.play();
    }
}
```

---

## Instrucciones de refactorización

1. **Identifica la operación de alto nivel:**
   - En este caso: “Reproducir película para un usuario”.

2. **Define una fachada:**
   - Crea una clase `MovieStreamingFacade` (o nombre similar).
   - Esta clase debe:
     - Recibir las dependencias de los servicios (por constructor o crearlas internamente).
     - Tener un método de alto nivel, por ejemplo:
       ```java
       public void watchMovie(String email, String password, String movieId)
       ```
     - Encapsular todos los pasos necesarios:
       - Autenticar
       - Verificar suscripción
       - Encontrar película
       - Configurar reproductor
       - Registrar historial
       - Reproducir

3. **Mueve la lógica de orquestación a la fachada:**
   - `Main` debe dejar de conocer los detalles de los servicios individuales.

4. **Refactoriza `Main`:**
   - Usa solo la fachada para lograr el comportamiento deseado, por ejemplo:
     ```java
     MovieStreamingFacade facade = new MovieStreamingFacade(
         new AuthService(),
         new SubscriptionService(),
         new MovieService(),
         new PlayerService(),
         new HistoryService()
     );

     facade.watchMovie(email, password, movieId);
     ```

5. **Piensa en el manejo de errores:**
   - Decide si la fachada:
     - Imprime los mensajes directamente, o
     - Devuelve valores/estados que `Main` pueda interpretar.

---

## Preguntas de reflexión

- ¿Qué código se simplificó más, el de `Main` o el de los servicios?
- ¿Qué pasaría si en el futuro se agrega una nueva validación (por ejemplo, límite de dispositivos)?
  - ¿En cuántos lugares tendrías que cambiar el código **sin** fachada?
  - ¿En cuántos lugares lo cambiarías **con** fachada?
- ¿Qué tan fácil sería ahora reemplazar, por ejemplo, el `AuthService` por una nueva implementación?

---

## Tips de implementación

- Mantén la **fachada delgada pero útil**:
  - Debe simplificar el uso del sistema.
  - No debería exponer todos los detalles internos del subsistema.
- Los servicios (`AuthService`, `SubscriptionService`, etc.) **no necesitan saber** que existe una fachada.
- La fachada puede:
  - Crear internamente los servicios, o
  - Recibirlos por inyección (especialmente útil en tests o en aplicaciones reales).

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).