package controller;

import model.TrigonometricModel;
import view.TrigonometricView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrigonometricController {
    private final TrigonometricView view;
    private final TrigonometricModel model;

    public TrigonometricController(TrigonometricView view, TrigonometricModel model) {
        this.view = view;
        this.model = model;

        this.view.sinButton.addActionListener(new FunctionListener("sin"));
        this.view.cosButton.addActionListener(new FunctionListener("cos"));
        this.view.tanButton.addActionListener(new FunctionListener("tan"));
    }

    class FunctionListener implements ActionListener {
        private final String function;

        public FunctionListener(String function) {
            this.function = function;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                double angle = Double.parseDouble(view.inputField.getText().trim());
                boolean isDegrees = view.modeBox.getSelectedItem().equals("Degrees");

                double result = model.calculate(function, angle, isDegrees);
                view.resultField.setText(String.format("%.6f", result));
            } catch (NumberFormatException ex) {
                view.resultField.setText("Invalid input.");
            } catch (Exception ex) {
                view.resultField.setText("Error: " + ex.getMessage());
            }
        }
    }
}
