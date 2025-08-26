package controller;

import model.NumberSystemModel;
import view.NumberSystemView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberSystemController {
    private final NumberSystemView view;
    private final NumberSystemModel model;

    public NumberSystemController(NumberSystemView view, NumberSystemModel model) {
        this.view = view;
        this.model = model;

        this.view.convertButton.addActionListener(new ConvertListener());
    }

    class ConvertListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int decimal = Integer.parseInt(view.decimalInput.getText().trim());

                view.binaryOutput.setText(model.toBinary(decimal));
                view.octalOutput.setText(model.toOctal(decimal));
                view.hexOutput.setText(model.toHex(decimal));
            } catch (NumberFormatException ex) {
                view.binaryOutput.setText("Invalid input");
                view.octalOutput.setText("Invalid input");
                view.hexOutput.setText("Invalid input");
            }
        }
    }
}
