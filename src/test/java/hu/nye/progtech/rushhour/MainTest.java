
package hu.nye.progtech.rushhour;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    // Elindítja a programot a megadott bemenettel,
    // és visszaadja a konzolra kiírt szöveget.
    private String runMain(String input) {

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        PrintStream originalErr = System.err;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));

            System.setOut(new PrintStream(
                    output, true, StandardCharsets.UTF_8
            ));

            Main.main(new String[0]);

            return output.toString(StandardCharsets.UTF_8);

        } finally {
            // Az eredeti konzolbeállítások visszaállítása.
            System.setIn(originalIn);
            System.setOut(originalOut);
            System.setErr(originalErr);
        }
    }

    @Test
    void shouldStartAndExitGame() {

        String result = runMain("TesztJatekos\n0\n");

        assertTrue(result.contains("RUSH HOUR"));
        assertTrue(result.contains("TesztJatekos"));
        assertTrue(result.contains("Kiléptél a játékból."));
    }

    @Test
    void shouldHandleInvalidStepInput() {

        String result = runMain("TesztJatekos\nA\nabc\n0\n");

        assertTrue(result.contains("Hibás lépésszám!"));
        assertTrue(result.contains("Kiléptél a játékból."));
    }

    @Test
    void shouldHandleInvalidVehicleMove() {

        String result = runMain("TesztJatekos\nZZ\n1\n0\n");

        assertTrue(result.contains("Érvénytelen lépés:"));
        assertTrue(result.contains("Kiléptél a játékból."));
    }
}
