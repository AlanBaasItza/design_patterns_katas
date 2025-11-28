# Facade – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo la clase `MovieStreamingFacade` como **fachada** del subsistema de streaming.
2. Se movió la lógica de orquestación (autenticar, verificar suscripción, buscar película, configurar reproductor, registrar historial y reproducir) desde `Main` hacia la fachada.
3. `Main` ahora:
   - Deja de conocer los detalles de `AuthService`, `SubscriptionService`, `MovieService`, `PlayerService`, `HistoryService`.
   - Solo utiliza un método de alto nivel: `watchMovie(...)`.
4. El subsistema (los servicios) se mantuvo prácticamente igual; la complejidad está ahora encapsulada en la fachada.

---

## Nueva estructura de clases relevantes

```text
AuthService
SubscriptionService
MovieService
PlayerService
HistoryService
MovieStreamingFacade   <- nueva fachada
Main                   <- cliente simplificado
```

---

## Ejemplo de uso de la Facade

En la solución, el `Main` se simplifica a:

```java
public class Main {
    public static void main(String[] args) {
        String email = "user@premium.com";
        String password = "1234";
        String movieId = "MOV-001";

        MovieStreamingFacade facade = new MovieStreamingFacade(
                new AuthService(),
                new SubscriptionService(),
                new MovieService(),
                new PlayerService(),
                new HistoryService()
        );

        facade.watchMovie(email, password, movieId);
    }
}
```

El método `watchMovie` se encarga de:

1. Autenticar al usuario.
2. Verificar su suscripción.
3. Buscar la película.
4. Configurar el reproductor.
5. Registrar el historial.
6. Reproducir la película.

---

## Salida esperada del programa

Una posible salida:

```text
Autenticando usuario: user@premium.com
Verificando suscripción para: user@premium.com
Buscando película con id: MOV-001
Configurando reproductor para: Película[MOV-001]
Registrando visualización de 'MOV-001' para usuario: user@premium.com
Reproduciendo película...
```

Si algo falla (por ejemplo, suscripción no activa), la fachada imprime un mensaje de error coherente y **no sigue con los pasos siguientes**.

---

## Cómo extender la funcionalidad

Supón que ahora la plataforma quiere:

- Validar el **número máximo de dispositivos conectados**.
- O aplicar un **control parental** según la película.

Con la fachada, puedes:

1. Agregar nuevos servicios o lógica interna dentro de `MovieStreamingFacade.watchMovie`.
2. Mantener **intacta** la interfaz pública usada por `Main` (y otros clientes).

Ejemplo (simplificado):

```java
public void watchMovie(String email, String password, String movieId) {
    if (!authService.authenticate(email, password)) {
        System.out.println("Error: credenciales inválidas.");
        return;
    }

    if (!subscriptionService.hasActiveSubscription(email)) {
        System.out.println("Error: suscripción no activa.");
        return;
    }

    // Nuevo: validar dispositivos o control parental aquí

    String movie = movieService.findMovie(movieId);
    if (movie == null) {
        System.out.println("Error: película no encontrada.");
        return;
    }

    playerService.configurePlayer(movie);
    historyService.registerView(email, movieId);
    playerService.play();
}
```

Los clientes siguen llamando a `watchMovie` sin enterarse de los cambios internos.  
Esto ilustra claramente el principio **Open/Closed**.

---

## Lecciones clave

- **Facade** no reemplaza al resto de clases; simplemente ofrece una **puerta de entrada** sencilla.
- Reduce el acoplamiento entre el código de alto nivel (clientes) y los detalles del subsistema.
- Facilita la evolución interna del sistema sin obligar a cambiar todos los lugares donde se usa.