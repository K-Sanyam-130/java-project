package battleship;

import javax.swing.*;
import java.awt.*;

public class CellButton extends JButton {

    public int row, col;
    public boolean hasShip = false;
    public boolean clicked = false;

    private GameController controller;

    // Colors
    private static final Color WATER = new Color(0, 120, 180);
    private static final Color MISS_COLOR = new Color(0, 170, 0); // unchanged

    public CellButton(int row, int col, GameController controller) {
        this.row = row;
        this.col = col;
        this.controller = controller;

        setBackground(WATER);
        setFocusPainted(false);
        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setForeground(Color.WHITE);

        addActionListener(e -> handleClick());
    }

    private void handleClick() {
        if (controller.isPlacementPhase()) {
            controller.placeShip(row, col);
        } else {
            controller.attack(row, col);
        }
    }

    // ---------- VISUAL METHODS ----------
    public void showShip() {
        setBackground(Color.DARK_GRAY);
    }

    public void hideShip() {
        if (!clicked) {
            setBackground(WATER);
            setText("");
        }
    }

    // HIT WITH PLAYER-SPECIFIC COLOR
    public void markHit(Color hitColor) {
        setBackground(hitColor);
        setText("X");
    }

    // MISS (UNCHANGED)
    public void markMiss() {
        setBackground(MISS_COLOR);
        setText("O");
    }
}
