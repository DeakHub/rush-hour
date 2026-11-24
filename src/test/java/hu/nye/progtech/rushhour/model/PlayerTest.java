package hu.nye.progtech.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void shouldCreateHumanAndComputerPlayers() {
        Player human = new Player(
                "Játékos 1", PlayerType.HUMAN, "A"
        );

        assertEquals("Játékos 1", human.getName());
        assertEquals(PlayerType.HUMAN, human.getType());
        assertEquals("A", human.getTargetVehicleId());

        Player computer = new Player(
                "Computer", PlayerType.COMPUTER, "B"
        );

        assertEquals(PlayerType.COMPUTER, computer.getType());
        assertEquals("B", computer.getTargetVehicleId());
    }

    @Test
    void shouldRejectInvalidPlayerData() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Player("", PlayerType.HUMAN, "A")
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Player("Player", PlayerType.HUMAN, "")
        );
        assertThrows(
                NullPointerException.class,
                () -> new Player("Player", null, "A")
        );
    }
}
