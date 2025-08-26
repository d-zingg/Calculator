package view;

import javax.swing.*;
import java.awt.*;

public class BinaryConverterView extends JPanel {
    public JComboBox<String> fromBox, toBox;
    public JTextField valueField;
    public JButton convertButton;
    public JTextField resultField;

    public BinaryConverterView() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] types = {"Binary", "Decimal", "Hex"};

        // From base
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("From:"), gbc);

        gbc.gridx = 1;
        fromBox = new JComboBox<>(types);
        add(fromBox, gbc);

        // To base
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("To:"), gbc);

        gbc.gridx = 1;
        toBox = new JComboBox<>(types);
        add(toBox, gbc);

        // Input label
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(new JLabel("Enter value to convert:"), gbc);

        // Input field
        gbc.gridy = 3;
        valueField = new JTextField(20);
        add(valueField, gbc);

        // Convert button
        gbc.gridy = 4;
        convertButton = new JButton("Convert");
        add(convertButton, gbc);

        // Result label
        gbc.gridy = 5;
        add(new JLabel("Result:"), gbc);

        // Result field
        gbc.gridy = 6;
        resultField = new JTextField(20);
        resultField.setEditable(false);
        add(resultField, gbc);
    }
}
