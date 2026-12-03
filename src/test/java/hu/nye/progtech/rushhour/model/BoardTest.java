package hu.nye.progtech.rushhour.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void shouldCreateBoardAndValidateItsVehicles() {
        Board board = new Board(6, 12, List.of());

        assertEquals(6, board.getRows());
        assertEquals(12, board.getColumns());
        assertTrue(board.getVehicles().isEmpty());

        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(0, 12, List.of())
        );

        Vehicle outside = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 0, 11
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, List.of(outside))
        );

        Vehicle first = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 1
        );
        Vehicle overlapping = new Vehicle(
                "B", 2, Orientation.VERTICAL, 0, 2
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, List.of(first, overlapping))
        );

        Vehicle duplicateId = new Vehicle(
                "A", 2, Orientation.VERTICAL, 2, 2
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Board(6, 12, List.of(first, duplicateId))
        );
    }

    @Test
    void shouldCheckWhetherCellsAreOccupied() {
        Vehicle vehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 2
        );
        Board board = new Board(6, 12, List.of(vehicle));

        assertTrue(board.isCellOccupied(1, 2));
        assertTrue(board.isCellOccupied(1, 3));
        assertFalse(board.isCellOccupied(4, 4));

        assertThrows(
                IllegalArgumentException.class,
                () -> board.isCellOccupied(6, 0)
        );
    }

    @Test
    void shouldMoveVehiclesAndRejectInvalidMoves() {
        Vehicle horizontal = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 1
        );
        Board board = new Board(6, 12, List.of(horizontal));

        Board movedRight = board.moveVehicle("A", 2);
        assertEquals(3, movedRight.getVehicles().get(0).getColumn());
        assertEquals(1, board.getVehicles().get(0).getColumn());

        Vehicle horizontalForLeft = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 3
        );
        Board leftBoard = new Board(6, 12, List.of(horizontalForLeft));
        assertEquals(
                1,
                leftBoard.moveVehicle("A", -2)
                        .getVehicles().get(0).getColumn()
        );

        Vehicle vertical = new Vehicle(
                "B", 2, Orientation.VERTICAL, 1, 2
        );
        Board verticalBoard = new Board(6, 12, List.of(vertical));
        assertEquals(
                3,
                verticalBoard.moveVehicle("B", 2)
                        .getVehicles().get(0).getRow()
        );

        Vehicle obstacleTarget = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 1
        );
        Vehicle obstacle = new Vehicle(
                "B", 2, Orientation.VERTICAL, 0, 3
        );
        Board blockedBoard = new Board(
                6, 12, List.of(obstacleTarget, obstacle)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> blockedBoard.moveVehicle("A", 1)
        );

        Vehicle nearEdge = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 1, 9
        );
        Board edgeBoard = new Board(6, 12, List.of(nearEdge));
        assertThrows(
                IllegalArgumentException.class,
                () -> edgeBoard.moveVehicle("A", 2)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> board.moveVehicle("X", 1)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> board.moveVehicle("A", 0)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> board.moveVehicle("A", 3)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> board.moveVehicle("A", -3)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> board.moveVehicle("A", 3, new Exit(
                        "A", 1, 11, Orientation.HORIZONTAL
                ))
        );
    }
}
