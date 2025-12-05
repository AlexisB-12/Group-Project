import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoteApp {
    private String currentNoteText = "";
    private String currentFilename = null;

    public void newNote() {
        currentNoteText = "";
        currentFilename = null;
    }

    public void setNoteText(String text) {
        this.currentNoteText = text;
    }

    public String getNoteText() {
        return currentNoteText;
    }

    public boolean saveAsNewFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(currentNoteText);
            currentFilename = filename; 
            return true;
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            return false;
        }
    }

    public boolean openNote(String filename) {
        try {
            currentNoteText = new String(Files.readAllBytes(Paths.get(filename)));
            currentFilename = filename;
            return true;
        } catch (IOException e) {
            System.out.println("Error opening file: " + e.getMessage());
            return false;
        }
    }

    public boolean saveChanges() {
        if (currentFilename == null) {
            System.out.println("No file associated with this note. Use saveAsNewFile().");
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(currentFilename))) {
            writer.write(currentNoteText);
            return true;
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            return false;
        }
    }
}
