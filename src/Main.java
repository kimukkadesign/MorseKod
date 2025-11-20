import java.util.Scanner; // Import Scanner so we can read keyboard input

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // Create scanner object to read user input

        // Display menu options
        System.out.println("Morse Code Converter");
        System.out.println("1. English to Morse");
        System.out.println("2. Morse to English");

        System.out.print("Choose option: "); // Ask user for menu choice
        int choice = scanner.nextInt();     // Read number (1 or 2)
        scanner.nextLine();                 // Clear leftover newline

        try {

            if (choice == 1) { // If user chooses English → Morse
                System.out.print("Enter English text: ");  // Ask for English
                String text = scanner.nextLine();          // Read English text
                System.out.println("Morse: " + MorseCodeMain.englishToMorse(text)); // Convert and print

            } else if (choice == 2) { // If user chooses Morse → English
                System.out.print("Enter Morse code: ");   // Ask for Morse
                String text = scanner.nextLine();         // Read Morse text
                System.out.println("English: " + MorseCodeMain.morseToEnglish(text)); // Convert and print

            } else {
                // Error handler: invalid menu number
                System.out.println("Invalid menu option.");
            }

        } catch (IllegalArgumentException ex) {
            // Error handler 1: known user mistakes (invalid characters)
            System.out.println(ex.getMessage());

        } catch (Exception ex) {
            // Error handler 2: unexpected system errors
            System.out.println("Unexpected error: " + ex.getMessage());
        }

        scanner.close(); // Close scanner to prevent memory leak
    }
}
