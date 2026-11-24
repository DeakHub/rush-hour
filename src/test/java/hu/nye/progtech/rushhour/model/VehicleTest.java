package hu.nye.progtech.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    @Test
    void shouldMoveVehiclesAlongTheirOrientation() {
        Vehicle horizontal = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );
        Vehicle movedHorizontal = horizontal.move(2);

        assertEquals(4, movedHorizontal.getColumn());
        assertEquals(1, movedHorizontal.getRow());
        assertEquals(2, horizontal.getColumn());

        Vehicle vertical = new Vehicle(
                "B", 3, Orientation.VERTICAL, 1, 2
        );
        Vehicle movedVertical = vertical.move(2);

        assertEquals(3, movedVertical.getRow());
        assertEquals(2, movedVertical.getColumn());
    }

    @Test
    void shouldRejectInvalidVehicleMovementAndLength() {
        Vehicle vehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> vehicle.move(0)
        );

        Vehicle atTop = new Vehicle(
                "B", 2, Orientation.VERTICAL, 0, 2
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> atTop.move(-1)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle(
                        "A", 0, Orientation.HORIZONTAL, 0, 0
                )
        );
    }
}
