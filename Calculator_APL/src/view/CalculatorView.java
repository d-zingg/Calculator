package view;

import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JPanel {
    private final JTextField display;
    public final JButton[] buttons = new JButton[17];

    public CalculatorView() {
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "%", "=", "+",
                "C"
        };
        for (int i = 0; i < labels.length; i++) {
            buttons[i] = new JButton(labels[i]);
            buttons[i].setFont(new Font("Arial", Font.PLAIN, 18));
            panel.add(buttons[i]);
        }
        add(panel, BorderLayout.CENTER);
    }

    public JTextField getDisplay() {
        return display;
    }
}
