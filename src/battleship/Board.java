package battleship;

import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {

    private CellButton[][] cells = new CellButton[10][10];
    private Player player;
    private GameController controller;

    // 🔥 HIT COLORS
    private static final Color P1_HIT_COLOR = Color.YELLOW;
    private static final Color P2_HIT_COLOR = Color.RED;

    public Board(Player player, GameController controller) {
        this.player = player;
        this.controller = controller;

        setLayout(new GridLayout(11, 11));
        setBackground(Color.DARK_GRAY);

        // Top-left empty
        add(new JLabel(""));

        // Column headers
        for (int c = 1; c <= 10; c++) {
            JLabel lbl = new JLabel(String.valueOf(c), SwingConstants.CENTER);
            lbl.setForeground(Color.WHITE);
            add(lbl);
        }

        // Rows A–J
        for (int r = 0; r < 10; r++) {
            JLabel rowLabel = new JLabel(String.valueOf((char) ('A' + r)));
            rowLabel.setForeground(Color.WHITE);
            add(rowLabel);

            for (int c = 0; c < 10; c++) {
                cells[r][c] = new CellButton(r, c, controller);
                add(cells[r][c]);
            }
        }
    }

    // --------------------------------------------------
    // SHIP PLACEMENT
    // --------------------------------------------------
    public boolean canPlaceShip(int row, int col, int length, boolean horizontal) {
        for (int i = 0; i < length; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);

            if (r < 0 || r >= 10 || c < 0 || c >= 10)
                return false;
            if (cells[r][c].hasShip)
                return false;
        }
        return true;
    }

    public void placeShip(int row, int col, int length, boolean horizontal) {
        for (int i = 0; i < length; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);
            cells[r][c].hasShip = true;
            cells[r][c].showShip();
        }
    }

    // --------------------------------------------------
    // ATTACK (PLAYER-SPECIFIC HIT COLOR)
    // --------------------------------------------------
    public boolean attack(int row, int col) {

        CellButton cell = cells[row][col];
        if (cell.clicked) return false;

        cell.clicked = true;

        if (cell.hasShip) {

            Color hitColor =
                    controller.isP1Turn() ? P2_HIT_COLOR : P1_HIT_COLOR;
            // Explanation:
            // If P1 is attacking → enemy is P2 → RED
            // If P2 is attacking → enemy is P1 → YELLOW

            cell.markHit(hitColor);
            player.incrementScore();
            return true;

        } else {
            cell.markMiss();
            return false;
        }
    }

    // --------------------------------------------------
    // SHIP SUNK SUPPORT
    // --------------------------------------------------
    public boolean isShipSunkAt(int row, int col) {
        if (!cells[row][col].hasShip) return false;
        boolean[][] visited = new boolean[10][10];
        return !hasUnhitConnectedShipCell(row, col, visited);
    }

    private boolean hasUnhitConnectedShipCell(int r, int c, boolean[][] visited) {
        if (r < 0 || r >= 10 || c < 0 || c >= 10) return false;
        if (visited[r][c]) return false;
        if (!cells[r][c].hasShip) return false;

        visited[r][c] = true;

        if (!cells[r][c].clicked) return true;

        return hasUnhitConnectedShipCell(r + 1, c, visited)
            || hasUnhitConnectedShipCell(r - 1, c, visited)
            || hasUnhitConnectedShipCell(r, c + 1, visited)
            || hasUnhitConnectedShipCell(r, c - 1, visited);
    }

    // --------------------------------------------------
    // UTILITIES
    // --------------------------------------------------
    public void hideAllShips() {
        for (CellButton[] row : cells)
            for (CellButton cell : row)
                cell.hideShip();
    }

    public int remainingShipCells() {
        int count = 0;
        for (CellButton[] row : cells)
            for (CellButton cell : row)
                if (cell.hasShip && !cell.clicked)
                    count++;
        return count;
    }
}
