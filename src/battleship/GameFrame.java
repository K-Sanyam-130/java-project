package battleship;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private JLabel infoLabel;
    private JLabel shipLabel;
    private JLabel scoreLabel;
    private JProgressBar shipBar;

    private JButton rotateBtn;
    private JPanel centerPanel;

    private GameController controller;

    // AquaStrike Theme Colors
    private static final Color BG = new Color(30, 30, 30);
    private static final Color PANEL = new Color(43, 43, 43);
    private static final Color TEXT = Color.WHITE;
    private static final Color ACCENT = new Color(0, 170, 220);

    public GameFrame(
            String p1Name, String p2Name,
            String p1Hit, String p1Miss,
            String p2Hit, String p2Miss
    ) {

        setTitle("AquaStrike - Gameplay");
        setSize(1200, 700);
        setMinimumSize(new Dimension(1000, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        controller = new GameController(
                this,
                p1Name, p2Name,
                p1Hit, p1Miss,
                p2Hit, p2Miss
        );

        // ---------- TOP PANEL ----------
        JPanel top = new JPanel(new GridLayout(4, 1, 0, 6));
        top.setBackground(PANEL);
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        infoLabel = createLabel(TEXT);
        shipLabel = createLabel(ACCENT);
        scoreLabel = createLabel(ACCENT);

        shipBar = new JProgressBar(0, 17);
        shipBar.setValue(17);
        shipBar.setStringPainted(true);
        shipBar.setForeground(ACCENT);
        shipBar.setBackground(Color.DARK_GRAY);

        top.add(infoLabel);
        top.add(shipLabel);
        top.add(scoreLabel);
        top.add(shipBar);

        add(top, BorderLayout.NORTH);

        // ---------- CENTER PANEL (DYNAMIC BOARD SWITCHING) ----------
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BG);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(centerPanel, BorderLayout.CENTER);

        // ---------- BOTTOM CONTROLS ----------
        rotateBtn = createButton("Rotate Ship");
        rotateBtn.addActionListener(e -> controller.toggleOrientation());

        JPanel bottom = new JPanel();
        bottom.setBackground(BG);
        bottom.add(rotateBtn);
        add(bottom, BorderLayout.SOUTH);

        refreshUI();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------- UI HELPERS ----------
    private JLabel createLabel(Color color) {
        JLabel lbl = new JLabel("", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(color);
        return lbl;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(180, 40));
        btn.setBackground(ACCENT);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        return btn;
    }

    // ---------- MAIN UI UPDATE ----------
    public void refreshUI() {

        centerPanel.removeAll();

        // -------- PLACEMENT PHASE --------
        if (controller.isPlacementPhase()) {

            rotateBtn.setVisible(true);

            infoLabel.setText(
                    controller.getCurrentPlayerName() + ": Place your ships"
            );

            shipLabel.setText(
                    "Current Ship Length: "
                            + controller.getCurrentShipLength()
                            + " | Orientation: "
                            + controller.getOrientation()
            );

            shipBar.setValue(17);
            shipBar.setString("Enemy Ship Cells: 17 / 17");

            // Show ONLY current player's board
            centerPanel.add(
                    controller.isP1Turn()
                            ? controller.getBoard1()
                            : controller.getBoard2(),
                    BorderLayout.CENTER
            );
        }
        // -------- ATTACK PHASE --------
        else if (controller.getPhase() == Phase.ATTACK) {

            rotateBtn.setVisible(false);
            shipLabel.setText("");

            int remaining = controller.remainingEnemyShips();

            infoLabel.setText(
                    controller.getCurrentPlayerName()
                            + " Turn | Enemy ship cells remaining: "
                            + remaining
            );

            shipBar.setValue(remaining);
            shipBar.setString("Enemy Ship Cells: " + remaining + " / 17");

            // Show ONLY opponent board
            centerPanel.add(
                    controller.isP1Turn()
                            ? controller.getBoard2()
                            : controller.getBoard1(),
                    BorderLayout.CENTER
            );
        }

        // -------- SCORE --------
        scoreLabel.setText(
                "Score: "
                        + controller.getP1Name() + " = " + controller.getP1Score()
                        + " | "
                        + controller.getP2Name() + " = " + controller.getP2Score()
        );

        centerPanel.revalidate();
        centerPanel.repaint();
    }

    // ---------- GAME OVER HANDLER ----------
    public void showGameOver(
            String winner,
            String p1Name, int p1Score,
            String p2Name, int p2Score
    ) {
        dispose();
        new EndGameFrame(winner, p1Name, p1Score, p2Name, p2Score);
    }
}
