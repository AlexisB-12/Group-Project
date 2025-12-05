import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class WordleGame {

    private String secretWord;
    private List<String> wordList;
    private final int MAX_ATTEMPTS = 6;

    public WordleGame(String wordFile) {
        loadWords(wordFile);
        startNewGame();
    }

    // Load possible words from file
    private void loadWords(String filename) {
        try {
            wordList = Files.readAllLines(Paths.get(filename));
        } catch (IOException e) {
            System.out.println("Failed to load word list: " + e.getMessage());
            wordList = new ArrayList<>();
        }
    }

    // Start a new game
    public void startNewGame() {
        if (wordList.isEmpty()) {
            System.out.println("Word list is empty. Add words to the file.");
            return;
        }
        Random rand = new Random();
        secretWord = wordList.get(rand.nextInt(wordList.size())).toLowerCase();
    }

    // Play the game in the console
    public void play() {
        if (secretWord == null) {
            System.out.println("No secret word. Cannot play.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Wordle!");
        System.out.println("Guess the 5-letter word. You have 6 attempts.\n");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            String guess = "";

            while (true) {
                System.out.print("Attempt " + attempt + ": ");
                guess = sc.nextLine().trim().toLowerCase();

                if (guess.length() == 5)
                    break;
                else
                    System.out.println("Invalid guess! Word must be exactly 5 letters.\n");
            }

            String result = evaluateGuess(guess);
            System.out.println(result + "\n");

            if (guess.equals(secretWord)) {
                System.out.println("You guessed the word!");
                return;
            }
        }

        System.out.println("Out of attempts! The word was: " + secretWord);
    }

    // Evaluate a guess and return feedback with colored squares
    private String evaluateGuess(String guess) {
        char[] result = new char[5];
        boolean[] used = new boolean[5];

        // First pass: Green squares
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                result[i] = 'G'; // Green
                used[i] = true;
            }
        }

        // Second pass: Yellow and Gray
        for (int i = 0; i < 5; i++) {
            if (result[i] == 'G')
                continue;

            boolean found = false;
            for (int j = 0; j < 5; j++) {
                if (!used[j] && guess.charAt(i) == secretWord.charAt(j)) {
                    result[i] = 'Y'; // Yellow
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found)
                result[i] = 'B'; // Black
        }

        // Convert to symbols 
        StringBuilder output = new StringBuilder();
        for (char c : result) {
            if (c == 'G') output.append("🟩");
            else if (c == 'Y') output.append("🟨");
            else output.append("⬛");
        }

        // Show guess and feedback side-by-side
        return guess.toUpperCase() + "   " + output;
    }
}
