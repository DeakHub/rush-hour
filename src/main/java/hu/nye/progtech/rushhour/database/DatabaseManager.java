
package hu.nye.progtech.rushhour.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DatabaseManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseManager.class);

    private final String databaseUrl;

    public DatabaseManager() {
        this("jdbc:sqlite:rushhour.db");
    }

    public DatabaseManager(String databaseUrl) {
        this.databaseUrl = databaseUrl;
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(databaseUrl);
    }

    public void initializeDatabase() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS high_scores (
                    player_name TEXT PRIMARY KEY,
                    wins INTEGER NOT NULL DEFAULT 0
                )
                """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);
            LOGGER.info("Az adatbázis sikeresen inicializálva.");
        } catch (SQLException exception) {
            LOGGER.error("Nem sikerült inicializálni az adatbázist.", exception);
            throw exception;
        }
    }

    public void recordWin(String playerName) throws SQLException {

        String sql = """
            INSERT INTO high_scores (player_name, wins)
            VALUES (?, 1)
            ON CONFLICT(player_name)
            DO UPDATE SET wins = wins + 1
            """;

        try (Connection connection = connect();
             java.sql.PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, playerName);
            statement.executeUpdate();
            LOGGER.info("A(z) {} játékos győzelme rögzítve.", playerName);
        } catch (SQLException exception) {
            LOGGER.error("Nem sikerült rögzíteni a(z) {} játékos győzelmét.",
                    playerName, exception);
            throw exception;
        }
    }

    public void printHighScores() throws SQLException {

        String sql = """
            SELECT player_name, wins
            FROM high_scores
            ORDER BY wins DESC, player_name
            """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             java.sql.ResultSet resultSet = statement.executeQuery(sql)) {

            System.out.println();
            System.out.println("========= TOPLISTA =========");

            int position = 1;

            while (resultSet.next()) {
                System.out.println(
                        position + ". "
                                + resultSet.getString("player_name")
                                + " - "
                                + resultSet.getInt("wins")
                                + " győzelem"
                );

                position++;
            }

            if (position == 1) {
                System.out.println("Még nincs rögzített eredmény.");
            }

            System.out.println("============================");
            LOGGER.info("A ranglista sikeresen lekérdezve.");
        } catch (SQLException exception) {
            LOGGER.error("Nem sikerült lekérdezni a ranglistát.", exception);
            throw exception;
        }
    }


}
