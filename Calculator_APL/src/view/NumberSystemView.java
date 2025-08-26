package view;

import javax.swing.*;
import java.awt.*;

public class NumberSystemView extends JPanel {
    public JTextField decimalInput;
    public JButton convertButton;
    public JTextField binaryOutput;
    public JTextField octalOutput;
    public JTextField hexOutput;

    public NumberSystemView() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Decimal input
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Decimal:"), gbc);
        decimalInput = new JTextField(15);
        gbc.gridx = 1;
        add(decimalInput, gbc);

        // Convert button
        convertButton = new JButton("Convert");
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        add(convertButton, gbc);

        // Binary output
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        add(new JLabel("Binary:"), gbc);
        binaryOutput = new JTextField(20);
        binaryOutput.setEditable(false);
        gbc.gridx = 1;
        add(binaryOutput, gbc);

        // Octal output
        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Octal:"), gbc);
        octalOutput = new JTextField(20);
        octalOutput.setEditable(false);
        gbc.gridx = 1;
        add(octalOutput, gbc);

        // Hex output
        gbc.gridx = 0; gbc.gridy = 4;
        add(new JLabel("Hexadecimal:"), gbc);
        hexOutput = new JTextField(20);
        hexOutput.setEditable(false);
        gbc.gridx = 1;
        add(hexOutput, gbc);
    }
}
