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
                () -> vehicle.move(3)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> vehicle.move(-3)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle(
                        "A", 0, Orientation.HORIZONTAL, 0, 0
                )
        );
    }
    //Ez lefedi a hiányzó konstruktorhibákat is.
    @Test
    void shouldRejectInvalidVehicleConstructorArguments() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle(null, 2, Orientation.HORIZONTAL, 0, 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle(" ", 2, Orientation.HORIZONTAL, 0, 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle("A", 2, Orientation.HORIZONTAL, -1, 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle("A", 2, Orientation.HORIZONTAL, 0, -1)
        );

        assertThrows(
                NullPointerException.class,
                () -> new Vehicle("A", 2, null, 0, 0)
        );
    }
    //Ezzel az egyenlőségvizsgálat különböző eseteit is ellenőrizzük.
    @Test
    void shouldCompareVehiclesAndGenerateHashCode() {
        Vehicle vehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );

        Vehicle sameVehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );

        assertEquals(vehicle, vehicle);
        assertEquals(vehicle, sameVehicle);
        assertEquals(vehicle.hashCode(), sameVehicle.hashCode());

        assertNotEquals(vehicle, null);
        assertNotEquals(vehicle, "A");

        assertNotEquals(vehicle,
                new Vehicle("B", 2, Orientation.HORIZONTAL, 1, 2));

        assertNotEquals(vehicle,
                new Vehicle("A", 3, Orientation.HORIZONTAL, 1, 2));

        assertNotEquals(vehicle,
                new Vehicle("A", 2, Orientation.VERTICAL, 1, 2));

        assertNotEquals(vehicle,
                new Vehicle("A", 2, Orientation.HORIZONTAL, 2, 2));

        assertNotEquals(vehicle,
                new Vehicle("A", 2, Orientation.HORIZONTAL, 1, 3));
    }
    @Test
    void shouldReturnVehicleInformationAsString() {
        Vehicle vehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );

        assertEquals(
                "Vehicle{id='A', length=2, orientation=HORIZONTAL, row=1, column=2}",
                vehicle.toString()
        );
    }
}
