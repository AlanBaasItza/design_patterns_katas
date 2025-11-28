# State – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Eliminar los `if/else` basados en el estado del reproductor.
- Modelar cada **estado** como una clase con su propio comportamiento.
- Hacer que el reproductor cambie dinámicamente su comportamiento según su estado.

Usa el patrón **State** para organizar el comportamiento del reproductor de música.

---

## Contexto

Estás construyendo un **reproductor de música** muy simple.  
El reproductor puede estar en estos estados:

- `"STOPPED"`
- `"PLAYING"`
- `"PAUSED"`

Las acciones disponibles son:

- `play()`
- `pause()`
- `stop()`

La implementación actual:

- Usa un atributo `state` de tipo `String`.
- Contiene lógica condicional en cada método (`play`, `pause`, `stop`) para decidir qué hacer según el valor de `state`.

Esto hace que:

- El código sea difícil de leer y mantener.
- La clase `MusicPlayer` concentre demasiadas responsabilidades.
- Agregar un nuevo estado (por ejemplo, `FAST_FORWARD`) implique modificar varios métodos con nuevos `if/else`.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// MusicPlayer.java (versión simplificada)
public class MusicPlayer {

    private String state = "STOPPED";

    public void play() {
        if ("STOPPED".equals(state)) {
            System.out.println("Iniciando reproducción de la canción...");
            state = "PLAYING";
        } else if ("PAUSED".equals(state)) {
            System.out.println("Reanudando reproducción...");
            state = "PLAYING";
        } else if ("PLAYING".equals(state)) {
            System.out.println("La canción ya se está reproduciendo.");
        }
    }

    public void pause() {
        if ("PLAYING".equals(state)) {
            System.out.println("Pausando la reproducción.");
            state = "PAUSED";
        } else if ("STOPPED".equals(state)) {
            System.out.println("No se puede pausar. El reproductor está detenido.");
        } else if ("PAUSED".equals(state)) {
            System.out.println("La reproducción ya está pausada.");
        }
    }

    public void stop() {
        if ("PLAYING".equals(state) || "PAUSED".equals(state)) {
            System.out.println("Deteniendo la reproducción.");
            state = "STOPPED";
        } else if ("STOPPED".equals(state)) {
            System.out.println("El reproductor ya está detenido.");
        }
    }

    public String getState() {
        return state;
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer();

        System.out.println("Estado inicial: " + player.getState());

        player.play();
        System.out.println("Estado actual: " + player.getState());

        player.pause();
        System.out.println("Estado actual: " + player.getState());

        player.play();
        System.out.println("Estado actual: " + player.getState());

        player.stop();
        System.out.println("Estado actual: " + player.getState());

        player.stop();
        System.out.println("Estado actual: " + player.getState());
    }
}
```

---

## Instrucciones de refactorización

1. **Define la interfaz de estado (`PlayerState`):**
   - Debe declarar métodos para las acciones que dependen del estado:
     ```java
     void play(MusicPlayer player);
     void pause(MusicPlayer player);
     void stop(MusicPlayer player);
     ```

2. **Crea los estados concretos:**
   - `StoppedState`
   - `PlayingState`
   - `PausedState`

   Cada uno debe:
   - Implementar la interfaz `PlayerState`.
   - Definir el comportamiento adecuado para `play`, `pause` y `stop` en ese estado.
   - Cambiar el estado actual del `MusicPlayer` cuando sea apropiado (por ejemplo, de `StoppedState` a `PlayingState`).

3. **Refactoriza `MusicPlayer` para que use un `PlayerState`:**
   - Remueve el `String state`.
   - Agrega un atributo `PlayerState currentState`.
   - Inicialízalo con una instancia de `StoppedState`.
   - Implementa métodos:
     ```java
     public void setState(PlayerState state) { ... }
     public PlayerState getState() { ... } // opcional, para debug
     ```
   - En los métodos `play`, `pause`, `stop`, delega la lógica a `currentState`:
     ```java
     public void play() {
         currentState.play(this);
     }
     ```

4. **Refactoriza `Main`:**
   - La lógica de uso del reproductor puede ser la misma.
   - El código no debería necesitar conocer las clases de estado concretas.

---

## Preguntas de reflexión

- ¿Dónde está ahora la lógica que antes estaba en los `if/else`?
- ¿Qué tan fácil es agregar un nuevo estado (por ejemplo, `FAST_FORWARD`)?
- ¿Cómo se siente la legibilidad de la clase `MusicPlayer` después de la refactorización?
- ¿Qué tanto depende ahora el contexto de detalles de cada estado?

---

## Tips de implementación

- Evita exponer demasiado los detalles internos de `MusicPlayer`.  
  Idealmente, solo los estados deben llamar a `setState`.
- Usa `this` en los métodos de estado para cambiar el estado del reproductor:
  ```java
  player.setState(new PlayingState());
  ```
- Puedes agregar un método `toString()` a cada estado para facilitar debugging (por ejemplo, `return "PLAYING";`).

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).