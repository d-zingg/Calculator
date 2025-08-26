package controller;

import model.BinaryConverterModel;
import view.BinaryConverterView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BinaryConverterController {
    private final BinaryConverterView view;
    private final BinaryConverterModel model;

    public BinaryConverterController(BinaryConverterView view, BinaryConverterModel model) {
        this.view = view;
        this.model = model;

        // Register listener for convert button
        this.view.convertButton.addActionListener(new ConvertListener());
    }

    private class ConvertListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String from = (String) view.fromBox.getSelectedItem();
            String to = (String) view.toBox.getSelectedItem();
            String input = view.valueField.getText().trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "Please enter a value to convert.",
                        "Input Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                assert from != null;
                String result = model.convert(from, to, input);
                view.resultField.setText(result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view,
                        "Invalid input for selected base: " + ex.getMessage(),
                        "Conversion Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
