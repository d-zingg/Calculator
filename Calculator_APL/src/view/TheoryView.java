package view;

import javax.swing.*;
import java.awt.*;

public class TheoryView extends JPanel {
    public JTextField setAField;
    public JTextField setBField;
    public JButton unionButton;
    public JButton intersectionButton;
    public JButton differenceButton;
    public JTextArea resultArea;

    public TheoryView() {
        // Use BorderLayout for main panel
        setLayout(new BorderLayout(10, 10));

        // === Input Panel ===
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Sets"));

        inputPanel.add(new JLabel("Set A (comma separated):"));
        setAField = new JTextField();
        inputPanel.add(setAField);

        inputPanel.add(new JLabel("Set B (comma separated):"));
        setBField = new JTextField();
        inputPanel.add(setBField);

        // === Button Panel ===
        JPanel buttonPanel = new JPanel(new FlowLayout());
        unionButton = new JButton("Union");
        intersectionButton = new JButton("Intersection");
        differenceButton = new JButton("Difference");
        buttonPanel.add(unionButton);
        buttonPanel.add(intersectionButton);
        buttonPanel.add(differenceButton);

        // === Result Area ===
        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Add components to main panel
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }
}
