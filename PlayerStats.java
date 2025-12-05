import java.io.Serializable;

public class PlayerStats implements Serializable {
    private String nickname;
    private int wins;
    private int losses;

    public PlayerStats(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() { return nickname; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }

    public void addWin() { wins++; }
    public void addLoss() { losses++; }

    @Override
    public String toString() {
        return nickname + " - Wins: " + wins + ", Losses: " + losses;
    }
}
