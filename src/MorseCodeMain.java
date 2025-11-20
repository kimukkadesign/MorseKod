import java.util.HashMap; // Import HashMap so we can store key-value pairs

public class MorseCodeMain {

    // Create a map to convert English letters TO Morse code
    private static HashMap<Character, String> engToMorse = new HashMap<>();

    // Create a map to convert Morse code TO English letters
    private static HashMap<String, Character> morseToEng = new HashMap<>();

    // Static block runs once when the class is loaded
    static {

        // Put all English letters (A–Z) into the English→Morse map
        engToMorse.put('A', ".-");
        engToMorse.put('B', "-...");
        engToMorse.put('C', "-.-.");
        engToMorse.put('D', "-..");
        engToMorse.put('E', ".");
        engToMorse.put('F', "..-.");
        engToMorse.put('G', "--.");
        engToMorse.put('H', "....");
        engToMorse.put('I', "..");
        engToMorse.put('J', ".---");
        engToMorse.put('K', "-.-");
        engToMorse.put('L', ".-..");
        engToMorse.put('M', "--");
        engToMorse.put('N', "-.");
        engToMorse.put('O', "---");
        engToMorse.put('P', ".--.");
        engToMorse.put('Q', "--.-");
        engToMorse.put('R', ".-.");
        engToMorse.put('S', "...");
        engToMorse.put('T', "-");
        engToMorse.put('U', "..-");
        engToMorse.put('V', "...-");
        engToMorse.put('W', ".--");
        engToMorse.put('X', "-..-");
        engToMorse.put('Y', "-.--");
        engToMorse.put('Z', "--..");

        // Build the reverse mapping (Morse → English)
        for (Character c : engToMorse.keySet()) {          // Loop through each English letter
            morseToEng.put(engToMorse.get(c), c);          // Add reversed pair to the second map
        }
    }

    // Method: Convert English text to Morse code
    public static String englishToMorse(String text) {

        // Check if the input contains only letters or spaces
        if (!text.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Error: English input contains invalid characters.");
        }

        text = text.replace(" ", ""); // Remove spaces

        StringBuilder morse = new StringBuilder(); // Create empty StringBuilder to build Morse output

        // Convert each letter to Morse
        for (char c : text.toUpperCase().toCharArray()) { // Convert to uppercase and loop through characters
            morse.append(engToMorse.get(c)).append(" ");  // Add Morse translation and a space
        }

        return morse.toString().trim(); // Return final Morse string (remove trailing space)
    }

    // Method: Convert Morse code to English
    public static String morseToEnglish(String morse) {

        // Ensure only '.', '-', and spaces are used
        if (!morse.matches("[ .-]+")) {
            throw new IllegalArgumentException("Error: Morse code contains invalid symbols.");
        }

        String[] codes = morse.trim().split(" "); // Split Morse text by spaces into individual codes
        StringBuilder english = new StringBuilder(); // Create output builder

        // Loop through each Morse symbol
        for (String code : codes) {

            // If the code does not exist in the map → error
            if (!morseToEng.containsKey(code)) {
                throw new IllegalArgumentException("Error: Invalid Morse sequence encountered.");
            }

            english.append(morseToEng.get(code)); // Convert Morse to English letter
        }

        return english.toString(); // Return final English word
    }
}
