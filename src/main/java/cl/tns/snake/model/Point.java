package cl.tns.snake.model;

/**
 * Coordenada inmutable de grilla para el modelo Snake.
 */
public record Point(int x, int y) {

    public Point translate(Direction direction) {
        return new Point(x + direction.deltaX(), y + direction.deltaY());
    }
}
