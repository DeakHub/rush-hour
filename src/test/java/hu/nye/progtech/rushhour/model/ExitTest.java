package hu.nye.progtech.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExitTest {

    @Test
    void shouldCreateExitWithItsProperties() {
        Exit exit = new Exit(
                "A", 2, 11, Orientation.HORIZONTAL
        );

        assertEquals("A", exit.getVehicleId());
        assertEquals(2, exit.getRow());
        assertEquals(11, exit.getColumn());
        assertEquals(Orientation.HORIZONTAL, exit.getOrientation());
    }

    @Test
    void shouldRejectInvalidExitData() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Exit("", 2, 11, Orientation.HORIZONTAL)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Exit("A", -1, 11, Orientation.HORIZONTAL)
        );
        assertThrows(
                NullPointerException.class,
                () -> new Exit("A", 2, 11, null)
        );
    }
}
