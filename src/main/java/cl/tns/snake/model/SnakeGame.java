package cl.tns.snake.model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

/**
 * Modelo puro del juego Snake, sin dependencias de UI ni renderizado.
 */
public final class SnakeGame {
    private final int width;
    private final int height;
    private final Deque<Point> body;
    private Direction direction;
    private int pendingGrowth;

    private SnakeGame(int width, int height, Deque<Point> body, Direction direction) {
        this.width = width;
        this.height = height;
        this.body = body;
        this.direction = direction;
    }

    public static SnakeGame create(int width, int height, Point head, Direction direction, int initialLength) {
        validate(width, height, head, direction, initialLength);

        Deque<Point> body = new ArrayDeque<>();
        for (int index = 0; index < initialLength; index++) {
            body.addLast(new Point(
                    head.x() - direction.deltaX() * index,
                    head.y() - direction.deltaY() * index));
        }

        return new SnakeGame(width, height, body, direction);
    }

    public void changeDirection(Direction requestedDirection) {
        Objects.requireNonNull(requestedDirection, "requestedDirection no puede ser null");
        if (!direction.isOpposite(requestedDirection)) {
            direction = requestedDirection;
        }
    }

    public void tick() {
        body.addFirst(head().translate(direction));
        if (pendingGrowth > 0) {
            pendingGrowth--;
        } else {
            body.removeLast();
        }
    }

    public void grow() {
        pendingGrowth++;
    }

    public Point head() {
        return body.getFirst();
    }

    public Direction direction() {
        return direction;
    }

    public List<Point> body() {
        return Collections.unmodifiableList(new ArrayList<>(body));
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    private static void validate(int width, int height, Point head, Direction direction, int initialLength) {
        Objects.requireNonNull(head, "head no puede ser null");
        Objects.requireNonNull(direction, "direction no puede ser null");
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width y height deben ser mayores que cero");
        }
        if (initialLength < 1) {
            throw new IllegalArgumentException("initialLength debe ser mayor o igual que uno");
        }
        if (head.x() < 0 || head.x() >= width || head.y() < 0 || head.y() >= height) {
            throw new IllegalArgumentException("head debe estar dentro de los límites del tablero");
        }
    }
}
