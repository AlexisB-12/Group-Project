import java.io.*;
import java.util.HashMap;

public class StatsManager {
    private static final String FILE = "stats.dat";
    private HashMap<String, PlayerStats> stats = new HashMap<>();

    public StatsManager() {
        loadStats();
    }

    public PlayerStats getPlayer(String nickname) {
        return stats.computeIfAbsent(nickname, PlayerStats::new);
    }

    public void saveStats() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(stats);
        } catch (Exception e) {
            System.out.println("Error saving stats: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadStats() {
        File f = new File(FILE);
        if (!f.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            stats = (HashMap<String, PlayerStats>) in.readObject();
        } catch (Exception e) {
            System.out.println("Failed to load stats: " + e.getMessage());
        }
    }
}
