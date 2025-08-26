package view;

import javax.swing.*;
import java.awt.*;

public class ConversionView extends JPanel {
    public JTextField valueField;
    public JComboBox<String> fromBox, toBox;
    public JButton convertButton;
    public JTextArea resultArea;

    public ConversionView() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel valueLabel = new JLabel("Value to Convert:");
        valueField = new JTextField(10);
        JLabel fromLabel = new JLabel("From:");
        JLabel toLabel = new JLabel("To:");

        String[] units = {"Byte", "Kilobyte", "Megabyte", "Gigabyte"};
        fromBox = new JComboBox<>(units);
        toBox = new JComboBox<>(units);

        convertButton = new JButton("Convert");
        resultArea = new JTextArea(2, 20);
        resultArea.setEditable(false);

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0; gbc.gridy = 0;
        add(valueLabel, gbc);
        gbc.gridx = 1;
        add(valueField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(fromLabel, gbc);
        gbc.gridx = 1;
        add(fromBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(toLabel, gbc);
        gbc.gridx = 1;
        add(toBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(convertButton, gbc);

        gbc.gridy = 4;
        add(resultArea, gbc);
    }
}
