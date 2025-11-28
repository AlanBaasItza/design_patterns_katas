# State – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se introdujo la interfaz `PlayerState` como **State**.
2. Se crearon las clases de estado concretas:
   - `StoppedState`
   - `PlayingState`
   - `PausedState`
3. `MusicPlayer` ahora:
   - Mantiene una referencia a un `PlayerState` en lugar de un `String`.
   - Delegan las acciones `play`, `pause`, `stop` al estado actual.
   - Cambia de estado mediante `setState` cuando el estado actual así lo decide.
4. Se eliminaron los condicionales `if/else` basados en cadenas de texto.

---

## Nueva estructura de clases

```text
PlayerState        (interface)
   ↑
   ├── StoppedState   (Concrete State)
   ├── PlayingState   (Concrete State)
   └── PausedState    (Concrete State)

MusicPlayer        (Context)
Main               (Cliente)
```

---

## Ejemplo de uso del State

En la solución, el `Main` permanece casi igual:

```java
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
```

La gran diferencia está en la implementación interna de `MusicPlayer` y los estados.

---

## Salida esperada del programa

Una posible salida:

```text
Estado inicial: STOPPED
Iniciando reproducción de la canción...
Estado actual: PLAYING
Pausando la reproducción.
Estado actual: PAUSED
Reanudando reproducción...
Estado actual: PLAYING
Deteniendo la reproducción.
Estado actual: STOPPED
El reproductor ya está detenido.
Estado actual: STOPPED
```

*(Los textos exactos pueden variar dependiendo de tus mensajes, pero las transiciones deben ser coherentes.)*

---

## Cómo extender la funcionalidad

Supón que ahora quieres agregar un nuevo estado `FAST_FORWARD`:

1. **Crear una nueva clase de estado:**

   ```java
   public class FastForwardState implements PlayerState {
       @Override
       public void play(MusicPlayer player) {
           System.out.println("Saliendo de avance rápido y reproduciendo normalmente...");
           player.setState(new PlayingState());
       }

       @Override
       public void pause(MusicPlayer player) {
           System.out.println("Pausando desde avance rápido...");
           player.setState(new PausedState());
       }

       @Override
       public void stop(MusicPlayer player) {
           System.out.println("Deteniendo la reproducción desde avance rápido.");
           player.setState(new StoppedState());
       }

       @Override
       public String getName() {
           return "FAST_FORWARD";
       }
   }
   ```

2. **Agregar un método en `MusicPlayer` para activar este estado** (si lo deseas), o dejar que algún estado lo active.

No necesitas modificar las clases existentes (como `PlayingState` o `PausedState`) si el nuevo comportamiento solo se usa al entrar explícitamente en ese estado.  
Esto muestra el principio **Open/Closed** en acción.

---

## Lecciones clave

- El patrón State ayuda a organizar comportamientos complejos que dependen del estado interno.
- Reduce el uso de grandes bloques de `if/else` y hace que la lógica sea más modular.
- Cada estado se convierte en una clase clara, fácil de leer, modificar y probar.