# snake-game

Juego básico de Snake para prueba de concepto.

## Build

```bash
mvn test
```

## API pública del modelo

La lógica principal está desacoplada de JavaFX/UI en el paquete `cl.tns.snake.model`.

- `Point(int x, int y)`: coordenada inmutable de grilla.
- `Direction`: enum `UP`, `RIGHT`, `DOWN`, `LEFT` con deltas `deltaX()` y `deltaY()`.
- `SnakeGame.create(int width, int height, Point head, Direction direction, int initialLength)`: crea una partida determinista.
- `SnakeGame#changeDirection(Direction)`: actualiza dirección, ignorando inversión directa inválida.
- `SnakeGame#tick()`: avanza un movimiento en la dirección actual.
- `SnakeGame#grow()`: programa crecimiento para el siguiente `tick()`.
- `SnakeGame#head()`: retorna la cabeza actual.
- `SnakeGame#direction()`: retorna la dirección actual.
- `SnakeGame#body()`: snapshot inmutable del cuerpo, cabeza primero.
- `SnakeGame#width()` / `SnakeGame#height()`: dimensiones del tablero.

Ejemplo mínimo:

```java
SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 3);
game.changeDirection(Direction.UP);
game.grow();
game.tick();
```
