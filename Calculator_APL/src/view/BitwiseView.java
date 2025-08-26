package view;

import model.BitwiseModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BitwiseView extends JPanel {
    public JComboBox<String> dataTypeBox;
    public JTextField num1Field, num2Field;
    public JButton andButton, orButton, xorButton;
    public JTextField resultField;

    private final BitwiseModel model;

    public BitwiseView() {
        model = new BitwiseModel();

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Data type:"), gbc);

        gbc.gridx = 1;
        dataTypeBox = new JComboBox<>(new String[]{"Binary", "Hex", "Decimal"});
        add(dataTypeBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Num 1:"), gbc);

        gbc.gridx = 1;
        num1Field = new JTextField(10);
        add(num1Field, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Num 2:"), gbc);

        gbc.gridx = 1;
        num2Field = new JTextField(10);
        add(num2Field, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Operator:"), gbc);

        gbc.gridx = 1;
        andButton = new JButton("AND");
        add(andButton, gbc);

        gbc.gridx = 2;
        orButton = new JButton("OR");
        add(orButton, gbc);

        gbc.gridx = 3;
        xorButton = new JButton("XOR");
        add(xorButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        add(new JLabel("Result:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        resultField = new JTextField(20);
        resultField.setEditable(false);
        add(resultField, gbc);

        // Register listeners inside view (controller logic here)
        andButton.addActionListener(new OperationListener());
        orButton.addActionListener(new OperationListener());
        xorButton.addActionListener(new OperationListener());
    }

    private class OperationListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String num1 = num1Field.getText().trim();
            String num2 = num2Field.getText().trim();
            String dataType = (String) dataTypeBox.getSelectedItem();

            if (num1.isEmpty() || num2.isEmpty()) {
                JOptionPane.showMessageDialog(BitwiseView.this, "Please enter both numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                String result;
                if (e.getSource() == andButton) {
                    result = model.and(num1, num2, dataType);
                } else if (e.getSource() == orButton) {
                    result = model.or(num1, num2, dataType);
                } else if (e.getSource() == xorButton) {
                    result = model.xor(num1, num2, dataType);
                } else {
                    result = "";
                }
                resultField.setText(result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(BitwiseView.this,
                        "Invalid input for " + dataType + ": " + ex.getMessage(),
                        "Conversion Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
