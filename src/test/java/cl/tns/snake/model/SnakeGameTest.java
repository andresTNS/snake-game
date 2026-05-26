package cl.tns.snake.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SnakeGameTest {

    @Test
    void moveAvanzaLaCabezaEnLaDireccionActualYMantieneLongitud() {
        SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 3);

        game.tick();

        assertEquals(new Point(5, 4), game.head());
        assertEquals(Direction.RIGHT, game.direction());
        assertEquals(List.of(new Point(5, 4), new Point(4, 4), new Point(3, 4)), game.body());
    }

    @Test
    void changeDirectionActualizaLaDireccionParaElSiguienteMovimiento() {
        SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 3);

        game.changeDirection(Direction.UP);
        game.tick();

        assertEquals(Direction.UP, game.direction());
        assertEquals(new Point(4, 3), game.head());
    }

    @Test
    void changeDirectionIgnoraInversionDirectaInvalidayMantieneDireccionActual() {
        SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.LEFT, 3);

        game.changeDirection(Direction.RIGHT);
        game.tick();

        assertEquals(Direction.LEFT, game.direction());
        assertEquals(new Point(3, 4), game.head());
    }

    @Test
    void growHaceQueElSiguienteMovimientoConserveLaColaYAumenteLongitud() {
        SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 2);

        game.grow();
        game.tick();

        assertEquals(List.of(new Point(5, 4), new Point(4, 4), new Point(3, 4)), game.body());
    }

    @Test
    void createRechazaDimensionesInvalidasYLongitudesMenoresAUno() {
        assertThrows(IllegalArgumentException.class, () -> SnakeGame.create(0, 10, new Point(4, 4), Direction.RIGHT, 3));
        assertThrows(IllegalArgumentException.class, () -> SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 0));
    }

    @Test
    void apiPublicaExponeSnapshotInmutableSinDependenciasDeUi() {
        SnakeGame game = SnakeGame.create(10, 10, new Point(4, 4), Direction.RIGHT, 2);

        assertThrows(UnsupportedOperationException.class, () -> game.body().add(new Point(99, 99)));
        assertTrue(game.getClass().getPackageName().startsWith("cl.tns.snake.model"));
    }
}
