package battleship;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class PlayerSetupFrame extends JFrame {

    private static final Color BG = new Color(30, 30, 30);
    private static final Color PANEL = new Color(43, 43, 43);
    private static final Color TEXT = Color.WHITE;
    private static final Color BORDER = new Color(85, 85, 85);
    private static final Color ACCENT = new Color(60, 125, 217);

    public PlayerSetupFrame() {

        setTitle("Player Setup");
        setSize(800, 500);
        setMinimumSize(new Dimension(700, 450));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(BG);
        setResizable(true);

        JLabel title = new JLabel("PLAYER SETUP", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(TEXT);
        title.setBorder(new EmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(BG);
        center.setLayout(new BoxLayout(center, BoxLayout.X_AXIS));
        center.setBorder(new EmptyBorder(20, 30, 20, 30));

        PlayerPanel p1 = new PlayerPanel("Player 1");
        PlayerPanel p2 = new PlayerPanel("Player 2");

        center.add(p1);
        center.add(Box.createHorizontalStrut(30));
        center.add(p2);

        add(center, BorderLayout.CENTER);

        JButton start = new JButton("START MATCH");
        start.setFont(new Font("Segoe UI", Font.BOLD, 16));
        start.setPreferredSize(new Dimension(180, 45));
        start.setBackground(ACCENT);
        start.setForeground(TEXT);
        start.setFocusPainted(false);

        start.addActionListener(e -> {
            dispose();
            new GameFrame(
                    p1.name.getText(),
                    p2.name.getText(),
                    p1.hit.getText(),
                    p1.miss.getText(),
                    p2.hit.getText(),
                    p2.miss.getText()
            );
        });

        JPanel bottom = new JPanel();
        bottom.setBackground(BG);
        bottom.add(start);

        add(bottom, BorderLayout.SOUTH);
        setVisible(true);
    }

    private class PlayerPanel extends JPanel {

        JTextField name, hit, miss;

        PlayerPanel(String title) {

            setBackground(PANEL);
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(new TitledBorder(
                    new LineBorder(BORDER),
                    title,
                    TitledBorder.LEFT,
                    TitledBorder.TOP,
                    new Font("Segoe UI", Font.BOLD, 14),
                    TEXT
            ));

            name = createField(title);
            hit = createSmallField("X");
            miss = createSmallField("O");

            add(createRow("Name:", name));
            add(Box.createVerticalStrut(12));
            add(createRow("Hit Symbol:", hit));
            add(Box.createVerticalStrut(12));
            add(createRow("Miss Symbol:", miss));
        }

        private JPanel createRow(String labelText, JTextField field) {
            JPanel row = new JPanel(new BorderLayout(10, 0));
            row.setBackground(PANEL);

            JLabel label = new JLabel(labelText);
            label.setForeground(TEXT);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 14));

            row.add(label, BorderLayout.WEST);
            row.add(field, BorderLayout.CENTER);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

            return row;
        }

        private JTextField createField(String text) {
            JTextField tf = new JTextField(text);
            tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
            return tf;
        }

        private JTextField createSmallField(String text) {
            JTextField tf = new JTextField(text);
            tf.setMaximumSize(new Dimension(60, 32));
            tf.setHorizontalAlignment(JTextField.CENTER);
            return tf;
        }
    }
}
