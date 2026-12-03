package hu.nye.progtech.rushhour.service;

import hu.nye.progtech.rushhour.model.Board;
import hu.nye.progtech.rushhour.model.Exit;
import hu.nye.progtech.rushhour.model.Orientation;
import hu.nye.progtech.rushhour.model.Player;
import hu.nye.progtech.rushhour.model.PlayerType;
import hu.nye.progtech.rushhour.model.Vehicle;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Player human() {
        return new Player("Játékos 1", PlayerType.HUMAN, "A");
    }

    private Player computer() {
        return new Player("Computer", PlayerType.COMPUTER, "B");
    }

    private Exit humanExit() {
        return new Exit("A", 2, 11, Orientation.HORIZONTAL);
    }

    private Exit computerExit() {
        return new Exit("B", 0, 0, Orientation.VERTICAL);
    }

    private Game createGame(Board board) {
        return new Game(
                board, human(), computer(), humanExit(), computerExit()
        );
    }

    @Test
    void shouldCreateGameAndValidatePlayersAndTargets() {
        Board board = new Board(6, 12, List.of());
        Exit humanExit = humanExit();
        Exit computerExit = computerExit();
        Game game = new Game(
                board, human(), computer(), humanExit, computerExit
        );

        assertEquals(board, game.getBoard());
        assertEquals(human(), game.getHumanPlayer());
        assertEquals(computer(), game.getComputerPlayer());
        assertFalse(game.isFinished());
        assertNull(game.getWinner());
        assertSame(humanExit, game.getHumanExit());
        assertSame(computerExit, game.getComputerExit());

        assertTrue(game.isTargetVehicle("A"));
        assertTrue(game.isTargetVehicle("B"));
        assertFalse(game.isTargetVehicle("C"));

        Player computerAsHuman = new Player(
                "Computer", PlayerType.COMPUTER, "A"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Game(
                        board, computerAsHuman, computer(),
                        humanExit(), computerExit()
                )
        );

        Player sameTarget = new Player(
                "Computer", PlayerType.COMPUTER, "A"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Game(
                        board, human(), sameTarget,
                        humanExit(), computerExit()
                )
        );
    }

    @Test
    void shouldHandleHumanMovesAndWinnerStates() {
        Vehicle vehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 2, 1
        );
        Board board = new Board(6, 12, List.of(vehicle));
        Game game = createGame(board);

        assertThrows(
                IllegalArgumentException.class,
                () -> game.moveVehicle("A", 3)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> game.moveVehicle("A", -3)
        );
        assertTrue(game.isHumanTurn());

        game.moveVehicle("A", 1);

        assertEquals(
                2,
                game.getBoard().getVehicles().get(0).getColumn()
        );
        assertEquals(1, board.getVehicles().get(0).getColumn());

        Game winnerGame = createGame(new Board(6, 12, List.of()));
        winnerGame.finishGame(human());

        assertTrue(winnerGame.isFinished());
        assertEquals(human(), winnerGame.getWinner());

        Player unknown = new Player(
                "Ismeretlen", PlayerType.HUMAN, "C"
        );
        Game invalidWinnerGame = createGame(
                new Board(6, 12, List.of())
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> invalidWinnerGame.finishGame(unknown)
        );
        assertFalse(invalidWinnerGame.isFinished());

        Game alreadyFinishedGame = createGame(
                new Board(6, 12, List.of())
        );
        alreadyFinishedGame.finishGame(human());
        assertThrows(
                IllegalStateException.class,
                () -> alreadyFinishedGame.finishGame(computer())
        );
        assertThrows(
                IllegalStateException.class,
                () -> alreadyFinishedGame.moveVehicle("A", 1)
        );

        Vehicle targetAtExit = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 2, 9
        );
        Game exitGame = createGame(
                new Board(6, 12, List.of(targetAtExit))
        );
        exitGame.moveVehicle("A", 2);

        assertTrue(exitGame.isFinished());
        assertEquals(human(), exitGame.getWinner());
    }

    @Test
    void shouldHandleComputerMovesAndTurnRules() {
        Vehicle vehicleA = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 0, 0
        );
        Vehicle vehicleB = new Vehicle(
                "B", 2, Orientation.HORIZONTAL, 2, 0
        );
        Board board = new Board(
                6, 12, List.of(vehicleA, vehicleB)
        );
        Game game = new Game(
                board,
                human(),
                computer(),
                new Exit("A", 0, 11, Orientation.HORIZONTAL),
                new Exit("B", 5, 0, Orientation.VERTICAL)
        );

        game.moveVehicle("A", 1);
        List<Vehicle> afterHumanMove = game.getBoard().getVehicles();
        game.computerMove();

        assertNotEquals(afterHumanMove, game.getBoard().getVehicles());

        Game turnGame = new Game(
                new Board(
                        6, 6,
                        List.of(
                                new Vehicle(
                                        "A", 2,
                                        Orientation.HORIZONTAL, 0, 0
                                ),
                                new Vehicle(
                                        "B", 2,
                                        Orientation.HORIZONTAL, 3, 2
                                )
                        )
                ),
                human(),
                computer(),
                new Exit("A", 0, 5, Orientation.HORIZONTAL),
                new Exit("B", 5, 0, Orientation.VERTICAL)
        );
        turnGame.moveVehicle("A", 1);
        assertFalse(turnGame.isHumanTurn());
        turnGame.computerMove();
        assertTrue(turnGame.isHumanTurn());

        Game repeatedHumanTurnGame = new Game(
                new Board(
                        6, 6,
                        List.of(
                                new Vehicle(
                                        "A", 2,
                                        Orientation.HORIZONTAL, 0, 0
                                ),
                                new Vehicle(
                                        "B", 2,
                                        Orientation.HORIZONTAL, 3, 0
                                )
                        )
                ),
                human(),
                computer(),
                new Exit("A", 0, 5, Orientation.HORIZONTAL),
                new Exit("B", 5, 0, Orientation.VERTICAL)
        );
        repeatedHumanTurnGame.moveVehicle("A", 1);
        assertThrows(
                IllegalStateException.class,
                () -> repeatedHumanTurnGame.moveVehicle("A", 1)
        );

        Game finishedGame = createGame(new Board(6, 12, List.of()));
        finishedGame.finishGame(human());
        assertThrows(
                IllegalStateException.class,
                finishedGame::computerMove
        );

        Vehicle humanVehicle = new Vehicle(
                "A", 2, Orientation.HORIZONTAL, 2, 0
        );
        Vehicle computerVehicle = new Vehicle(
                "B", 2, Orientation.VERTICAL, 3, 4
        );
        Game computerWinnerGame = new Game(
                new Board(
                        6, 12, List.of(humanVehicle, computerVehicle)
                ),
                human(),
                computer(),
                new Exit("A", 2, 11, Orientation.HORIZONTAL),
                new Exit("B", 0, 4, Orientation.VERTICAL)
        );

        for (int i = 0; i < 100 && !computerWinnerGame.isFinished(); i++) {
            computerWinnerGame.moveVehicle(
                    "A", i % 2 == 0 ? 1 : -1
            );
            if (!computerWinnerGame.isFinished()) {
                computerWinnerGame.computerMove();
            }
        }

        assertTrue(computerWinnerGame.isFinished());
        assertEquals(computer(), computerWinnerGame.getWinner());
    }
}
