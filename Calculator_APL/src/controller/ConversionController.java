package controller;

import model.ConversionModel;
import view.ConversionView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConversionController {
    private final ConversionView view;
    private final ConversionModel model;

    public ConversionController(ConversionView view, ConversionModel model) {
        this.view = view;
        this.model = model;

        this.view.convertButton.addActionListener(new ConvertButtonListener());
    }

    class ConvertButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String inputText = view.valueField.getText().trim();

            try {
                double inputValue = Double.parseDouble(inputText);
                String fromUnit = (String) view.fromBox.getSelectedItem();
                String toUnit = (String) view.toBox.getSelectedItem();

                double result = model.convert(inputValue, fromUnit, toUnit);

                view.resultArea.setText(
                        String.format("%.4f %s = %.4f %s", inputValue, fromUnit, result, toUnit)
                );
            } catch (NumberFormatException ex) {
                view.resultArea.setText("Please enter a valid numeric value.");
            } catch (IllegalArgumentException ex) {
                view.resultArea.setText("Conversion error: " + ex.getMessage());
            }
        }
    }
}
