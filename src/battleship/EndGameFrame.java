package battleship;

import javax.swing.*;
import java.awt.*;

public class EndGameFrame extends JFrame {

    private static final Color BG = new Color(20, 24, 28);
    private static final Color PANEL = new Color(43, 43, 43);
    private static final Color ACCENT = new Color(0, 170, 220);
    private static final Color TEXT = Color.WHITE;

    public EndGameFrame(
            String winner,
            String p1, int p1Score,
            String p2, int p2Score
    ) {

        setTitle("AquaStrike - Match Result");
        setSize(500, 380);
        setMinimumSize(new Dimension(450, 330));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // ---------- TITLE ----------
        JLabel title = new JLabel("MATCH OVER", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // ---------- CENTER PANEL ----------
        JPanel center = new JPanel();
        center.setBackground(PANEL);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));

        JLabel winnerLabel = new JLabel("Winner: " + winner, SwingConstants.CENTER);
        winnerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        winnerLabel.setForeground(ACCENT);
        winnerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel stats = new JLabel(
                "<html><center>"
                        + p1 + " : " + p1Score + "<br><br>"
                        + p2 + " : " + p2Score
                        + "</center></html>",
                SwingConstants.CENTER
        );
        stats.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        stats.setForeground(TEXT);
        stats.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(winnerLabel);
        center.add(Box.createVerticalStrut(20));
        center.add(stats);

        add(center, BorderLayout.CENTER);

        // ---------- BUTTONS ----------
        JButton againBtn = createButton("Play Again");
        JButton exitBtn = createButton("Exit");

        againBtn.addActionListener(e -> {
            dispose();
            new LandingPage();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        JPanel bottom = new JPanel();
        bottom.setBackground(BG);
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));
        bottom.add(againBtn);
        bottom.add(Box.createHorizontalStrut(15));
        bottom.add(exitBtn);

        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setBackground(ACCENT);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        return btn;
    }
}
