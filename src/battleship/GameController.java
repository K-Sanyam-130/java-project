package battleship;

import javax.swing.JOptionPane;

public class GameController {

    private GameFrame frame;

    private Player p1, p2;
    private Board board1, board2;

    private boolean horizontal = true;
    private int currentShipIndex = 0;
    private boolean p1Turn = true;

    // Standard Battleship ship sizes
    private final int[] ships = {5, 4, 3, 3, 2};

    private Phase phase = Phase.P1_PLACEMENT;

    public GameController(
            GameFrame frame,
            String p1Name, String p2Name,
            String h1, String m1,
            String h2, String m2
    ) {

        this.frame = frame;

        p1 = new Player(p1Name);
        p2 = new Player(p2Name);

        board1 = new Board(p1, this);
        board2 = new Board(p2, this);
    }

    // --------------------------------------------------
    // ROTATION
    // --------------------------------------------------
    public void toggleOrientation() {
        if (!isPlacementPhase()) return;
        horizontal = !horizontal;
        frame.refreshUI();
    }

    public String getOrientation() {
        return horizontal ? "Horizontal" : "Vertical";
    }

    public int getCurrentShipLength() {
        return ships[currentShipIndex];
    }

    // --------------------------------------------------
    // SHIP PLACEMENT
    // --------------------------------------------------
    public boolean placeShip(int row, int col) {

        if (!isPlacementPhase()) return false;

        Board board = p1Turn ? board1 : board2;
        int length = ships[currentShipIndex];

        if (!board.canPlaceShip(row, col, length, horizontal)) {
            return false;
        }

        board.placeShip(row, col, length, horizontal);
        currentShipIndex++;

        if (currentShipIndex == ships.length) {
            currentShipIndex = 0;
            horizontal = true;

            if (phase == Phase.P1_PLACEMENT) {
                phase = Phase.P2_PLACEMENT;
                p1Turn = false;
            } else {
                phase = Phase.ATTACK;

                // Hide all ships before battle
                board1.hideAllShips();
                board2.hideAllShips();

                p1Turn = true;
            }
        }

        frame.refreshUI();
        return true;
    }

    // --------------------------------------------------
    // ATTACK (MISS + SHIP DESTROYED + GAME OVER)
    // --------------------------------------------------
    public void attack(int row, int col) {

        if (phase != Phase.ATTACK) return;

        Board enemy = p1Turn ? board2 : board1;

        boolean hit = enemy.attack(row, col);

        // ---------- HIT ----------
        if (hit) {

            // 🔥 SHIP DESTROYED CHECK
            if (enemy.isShipSunkAt(row, col)) {

                int remainingCells = enemy.remainingShipCells();

                JOptionPane.showMessageDialog(
                        frame,
                        "Ship Destroyed!\nRemaining ship cells: " + remainingCells,
                        "Ship Sunk",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

            // 🔥 GAME OVER CHECK
            if (enemy.remainingShipCells() == 0) {
                phase = Phase.GAME_OVER;

                frame.showGameOver(
                        p1Turn ? p1.getName() : p2.getName(),
                        p1.getName(), p1.getScore(),
                        p2.getName(), p2.getScore()
                );
                return;
            }
        }

        // ---------- MISS ----------
        if (!hit) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Miss!\nTurn switches to the other player.",
                    "Miss",
                    JOptionPane.INFORMATION_MESSAGE
            );

            p1Turn = !p1Turn;
        }

        frame.refreshUI();
    }

    // --------------------------------------------------
    // HELPERS
    // --------------------------------------------------
    public boolean isPlacementPhase() {
        return phase == Phase.P1_PLACEMENT || phase == Phase.P2_PLACEMENT;
    }

    public boolean isP1Turn() {
        return p1Turn;
    }

    public int remainingEnemyShips() {
        Board enemy = p1Turn ? board2 : board1;
        return enemy.remainingShipCells();
    }

    public String getCurrentPlayerName() {
        return p1Turn ? p1.getName() : p2.getName();
    }

    public String getP1Name() {
        return p1.getName();
    }

    public String getP2Name() {
        return p2.getName();
    }

    public int getP1Score() {
        return p1.getScore();
    }

    public int getP2Score() {
        return p2.getScore();
    }

    public Board getBoard1() {
        return board1;
    }

    public Board getBoard2() {
        return board2;
    }

    public Phase getPhase() {
        return phase;
    }
}
