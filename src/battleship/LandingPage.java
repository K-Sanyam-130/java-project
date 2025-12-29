package battleship;

import javax.swing.*;
import java.awt.*;

public class LandingPage extends JFrame {

    private static final Color BG = new Color(20, 24, 28);
    private static final Color ACCENT = new Color(0, 170, 220);
    private static final Color TEXT = Color.WHITE;

    public LandingPage() {

        setTitle("AquaStrike");
        setSize(600, 400);
        setMinimumSize(new Dimension(500, 350));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);
        setResizable(true);

        // ---------- GAME TITLE ----------
        JLabel title = new JLabel("AQUASTRIKE", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 48));
        title.setForeground(ACCENT);
        title.setBorder(BorderFactory.createEmptyBorder(60, 0, 10, 0));

        // ---------- TAGLINE ----------
        JLabel tagline = new JLabel(
                "Dominate the Seas. Strike with Precision.",
                SwingConstants.CENTER
        );
        tagline.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        tagline.setForeground(TEXT);
        tagline.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BG);
        titlePanel.add(title, BorderLayout.CENTER);
        titlePanel.add(tagline, BorderLayout.SOUTH);

        add(titlePanel, BorderLayout.NORTH);

        // ---------- BUTTONS ----------
        JButton startBtn = createButton("START GAME");
        JButton exitBtn = createButton("EXIT");

        startBtn.addActionListener(e -> {
            dispose();
            new PlayerSetupFrame();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BG);
        buttonPanel.add(startBtn);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // ---------- FOOTER ----------
        JLabel footer = new JLabel("© AquaStrike Naval Combat System", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        add(footer, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------- BUTTON STYLE ----------
    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setBackground(ACCENT);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(ACCENT.darker(), 2));
        return btn;
    }
}
