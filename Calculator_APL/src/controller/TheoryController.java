package controller;

import model.TheoryModel;
import view.TheoryView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Set;

public class TheoryController {
    private final TheoryModel model;
    private final TheoryView view;

    public TheoryController(TheoryModel model, TheoryView view) {
        this.model = model;
        this.view = view;

        view.unionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation("union");
            }
        });

        view.intersectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation("intersection");
            }
        });

        view.differenceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation("difference");
            }
        });
    }

    private void performOperation(String operation) {
        try {
            Set<String> setA = model.parseSet(view.setAField.getText());
            Set<String> setB = model.parseSet(view.setBField.getText());

            Set<String> result;
            switch (operation) {
                case "union" -> result = model.union(setA, setB);
                case "intersection" -> result = model.intersection(setA, setB);
                case "difference" -> result = model.difference(setA, setB);
                default -> throw new IllegalArgumentException("Unknown operation");
            }

            view.resultArea.setText("Result: " + result.toString());

        } catch (Exception ex) {
            view.resultArea.setText("Error: " + ex.getMessage());
        }
    }
}
