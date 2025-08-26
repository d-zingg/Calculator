package view;

import javax.swing.*;
import java.awt.*;

public class TrigonometricView extends JPanel {
    public JTextField inputField;
    public JComboBox<String> modeBox;
    public JButton sinButton, cosButton, tanButton;
    public JTextField resultField;

    public TrigonometricView() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Mode: Degrees or Radians
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Mode:"), gbc);

        gbc.gridx = 1;
        modeBox = new JComboBox<>(new String[]{"Degrees", "Radians"});
        add(modeBox, gbc);

        // Input
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Input Angle:"), gbc);

        gbc.gridx = 1;
        inputField = new JTextField(10);
        add(inputField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 2;
        sinButton = new JButton("sin");
        add(sinButton, gbc);

        gbc.gridx = 1;
        cosButton = new JButton("cos");
        add(cosButton, gbc);

        gbc.gridx = 2;
        tanButton = new JButton("tan");
        add(tanButton, gbc);

        // Result
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Result:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        resultField = new JTextField(15);
        resultField.setEditable(false);
        add(resultField, gbc);
    }
}
