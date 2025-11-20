import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MorseCodeTest {

    @Test
    public void testEnglishToMorse() {
        // Check that "HELLO" is correctly translated to Morse
        assertEquals(".... . .-.. .-.. ---",
                MorseCodeMain.englishToMorse("HELLO"));
    }

    @Test
    public void testMorseToEnglish() {
        // Check that the Morse codes convert back to "HELLO"
        assertEquals("HELLO",
                MorseCodeMain.morseToEnglish(".... . .-.. .-.. ---"));
    }

    @Test
    public void testFullWord() {
        // Check translation of HELLO WORLD (spaces removed)
        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..",
                MorseCodeMain.englishToMorse("HELLO WORLD"));
    }


    @Test
    public void testInvalidEnglishInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            MorseCodeMain.englishToMorse("HELLO123");
        });
    }

    @Test
    public void testInvalidMorseInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            MorseCodeMain.morseToEnglish(".... . @");
        });
    }
}
