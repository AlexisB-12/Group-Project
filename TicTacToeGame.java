import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGame extends JFrame implements ActionListener {
    private JButton[] buttons = new JButton[9];
    private String currentPlayer = "X";

    private String playerXName;
    private String playerOName;

    private StatsManager statsManager;

    public TicTacToeGame(StatsManager manager) {
        this.statsManager = manager;

        setTitle("Tic-Tac-Toe");
        setSize(400, 400);
        setLayout(new GridLayout(3, 3));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        askNicknames();

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 50));
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        setVisible(true);
    }

    private void askNicknames() {
        playerXName = JOptionPane.showInputDialog(this, "Enter nickname for Player X:");
        if (playerXName == null || playerXName.isBlank()) playerXName = "PlayerX";

        playerOName = JOptionPane.showInputDialog(this, "Enter nickname for Player O:");
        if (playerOName == null || playerOName.isBlank()) playerOName = "PlayerO";
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();

        if (!btn.getText().equals("")) return;

        btn.setText(currentPlayer);

        if (checkWin()) {
            gameOver(currentPlayer + " wins!");
        } else if (isBoardFull()) {
            gameOver("It's a draw!");
        } else {
            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }
    }

    private boolean checkWin() {
        int[][] wins = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };

        for (int[] w : wins) {
            if (buttons[w[0]].getText().equals(currentPlayer) &&
                buttons[w[1]].getText().equals(currentPlayer) &&
                buttons[w[2]].getText().equals(currentPlayer)) {
                return true;
            }
        }
        return false;
    }

    private boolean isBoardFull() {
        for (JButton b : buttons)
            if (b.getText().isEmpty())
                return false;
        return true;
    }

    private void gameOver(String message) {
        JOptionPane.showMessageDialog(this, message);

        // Update stats
        if (message.contains("X wins")) {
            statsManager.getPlayer(playerXName).addWin();
            statsManager.getPlayer(playerOName).addLoss();
        } else if (message.contains("O wins")) {
            statsManager.getPlayer(playerOName).addWin();
            statsManager.getPlayer(playerXName).addLoss();
        }

        statsManager.saveStats();

        int option = JOptionPane.showConfirmDialog(this, "Play again?", "Tic-Tac-Toe",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            dispose();
            new TicTacToeGame(statsManager);
        } else {
            dispose();
        }
    }
}
