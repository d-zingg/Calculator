package controller;

import model.BitwiseModel;
import view.BitwiseView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BitwiseController {
    private final BitwiseView view;
    private final BitwiseModel model;

    public BitwiseController(BitwiseView view, BitwiseModel model) {
        this.view = view;
        this.model = model;

        // Register listeners for buttons
        this.view.andButton.addActionListener(new OperationListener());
        this.view.orButton.addActionListener(new OperationListener());
        this.view.xorButton.addActionListener(new OperationListener());
    }

    private class OperationListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String num1 = view.num1Field.getText().trim();
            String num2 = view.num2Field.getText().trim();
            String dataType = (String) view.dataTypeBox.getSelectedItem();

            if (num1.isEmpty() || num2.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter both numbers.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String result;
            try {
                if (e.getSource() == view.andButton) {
                    result = model.and(num1, num2, dataType);
                } else if (e.getSource() == view.orButton) {
                    result = model.or(num1, num2, dataType);
                } else if (e.getSource() == view.xorButton) {
                    result = model.xor(num1, num2, dataType);
                } else {
                    result = "";
                }
                view.resultField.setText(result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Invalid input for " + dataType + ": " + ex.getMessage(),
                        "Conversion Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
