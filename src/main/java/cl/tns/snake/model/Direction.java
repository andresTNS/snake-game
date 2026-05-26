package cl.tns.snake.model;

/**
 * Direcciones cardinales válidas para el movimiento del Snake.
 */
public enum Direction {
    UP(0, -1),
    RIGHT(1, 0),
    DOWN(0, 1),
    LEFT(-1, 0);

    private final int deltaX;
    private final int deltaY;

    Direction(int deltaX, int deltaY) {
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }

    public int deltaX() {
        return deltaX;
    }

    public int deltaY() {
        return deltaY;
    }

    public boolean isOpposite(Direction other) {
        return other != null && deltaX + other.deltaX == 0 && deltaY + other.deltaY == 0;
    }
}
