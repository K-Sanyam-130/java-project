package battleship;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Always start Swing apps on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LandingPage();
        });
    }
}
