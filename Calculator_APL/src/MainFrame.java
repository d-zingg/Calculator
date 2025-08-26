import javax.swing.*;
import java.awt.*;

import controller.BinaryConverterController;
import controller.CalculatorController;
import model.BinaryConverterModel;
import model.CalculatorModel;
import view.CalculatorView;
import view.ConversionView;
import view.BitwiseView;
import view.BinaryConverterView;
import view.TrigonometricView;
import view.TheoryView;
import view.NumberSystemView;
import controller.ConversionController;
import model.ConversionModel;

public class MainFrame extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    private final static String CALCULATOR = "Calculator";
    private final static String CONVERSION = "Conversion";
    private final static String BITWISE = "Bitwise";
    private final static String BINARY_CONVERSION = "Binary Conversion";
    private final static String TRIGONOMETRIC = "Trigonometric";
    private final static String THEORY = "Theory";
    private final static String NUMBER_SYSTEM = "Number System";

    public MainFrame() {
        setTitle("The Thinker");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel with dropdown selector
        JPanel comboPanel = new JPanel();
        comboPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        comboPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] views = {
                CALCULATOR,
                BINARY_CONVERSION,
                CONVERSION,
                BITWISE,
                TRIGONOMETRIC,
                NUMBER_SYSTEM,
                THEORY
        };

        JComboBox<String> viewSelector = new JComboBox<>(views);
        viewSelector.setPreferredSize(new Dimension(200, 30));
        comboPanel.add(new JLabel("Select Operation:"));
        comboPanel.add(viewSelector);

        add(comboPanel, BorderLayout.NORTH);

        // Main content area with CardLayout
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Instantiate views and MVC wiring
        BitwiseView bitwiseView = new BitwiseView();

        // Calculator MVC
        CalculatorView calculatorView = new CalculatorView();
        CalculatorModel calculatorModel = new CalculatorModel();
        CalculatorController calculatorController = new CalculatorController(calculatorView, calculatorModel);

        // Conversion (Storage Unit Converter) MVC
        ConversionView View = new ConversionView();
        ConversionModel conversionModel = new ConversionModel();
        ConversionController conversionController = new ConversionController(View, conversionModel);

        // Binary Conversion MVC
        BinaryConverterView binaryConverterView = new BinaryConverterView();
        BinaryConverterModel binaryConverterModel = new BinaryConverterModel();
        BinaryConverterController binaryConverterController = new BinaryConverterController(binaryConverterView, binaryConverterModel);

        // Other Views
        TrigonometricView trigonometricView = new TrigonometricView();
        model.TrigonometricModel trigonometricModel = new model.TrigonometricModel();
        controller.TrigonometricController trigonometricController = new controller.TrigonometricController(trigonometricView, trigonometricModel);

        TheoryView theoryView = new TheoryView();
        model.TheoryModel theoryModel = new model.TheoryModel();
        controller.TheoryController theoryController = new controller.TheoryController(theoryModel,theoryView);


        NumberSystemView numberSystemView = new NumberSystemView();
        model.NumberSystemModel numberSystemModel = new model.NumberSystemModel();
        controller.NumberSystemController numberSystemController = new controller.NumberSystemController(numberSystemView, numberSystemModel);


        // Add views to card panel
        cardPanel.add(calculatorView, CALCULATOR);
        cardPanel.add(View, CONVERSION);
        cardPanel.add(bitwiseView, BITWISE);
        cardPanel.add(binaryConverterView, BINARY_CONVERSION);
        cardPanel.add(trigonometricView, TRIGONOMETRIC);
        cardPanel.add(numberSystemView, NUMBER_SYSTEM);
        cardPanel.add(theoryView, THEORY);

        add(cardPanel, BorderLayout.CENTER);

        // Dropdown selection listener
        viewSelector.addActionListener(e -> {
            String selected = (String) viewSelector.getSelectedItem();
            if (selected != null) {
                cardLayout.show(cardPanel, selected);
            }
        });

        setLocationRelativeTo(null); // Center window
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
