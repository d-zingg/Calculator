package controller;

import model.CalculatorModel;
import view.CalculatorView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController {
    private final CalculatorView view;
    private final CalculatorModel model;

    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean startNew = true;

    public CalculatorController(CalculatorView view, CalculatorModel model) {
        this.view = view;
        this.model = model;

        for (JButton button : view.buttons) {
            button.addActionListener(new ButtonListener());
        }
    }

    class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String cmd = e.getActionCommand();

            if (cmd.matches("[0-9]")) {
                if (startNew) {
                    currentInput = cmd;
                    startNew = false;
                } else {
                    currentInput += cmd;
                }
                view.getDisplay().setText(currentInput);
            } else if (cmd.matches("[+\\-*/%]")) {
                try {
                    firstNumber = Double.parseDouble(currentInput);
                    operator = cmd;
                    startNew = true;
                } catch (NumberFormatException ex) {
                    view.getDisplay().setText("Error");
                }
            } else if (cmd.equals("=")) {
                try {
                    double secondNumber = Double.parseDouble(currentInput);
                    double result = model.calculate(firstNumber, secondNumber, operator);
                    view.getDisplay().setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                    startNew = true;
                } catch (Exception ex) {
                    view.getDisplay().setText("Error");
                }
            } else if (cmd.equals("C")) {
                currentInput = "";
                operator = "";
                firstNumber = 0;
                startNew = true;
                view.getDisplay().setText("");
            }
        }
    }
}
