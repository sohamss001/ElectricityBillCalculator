import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class ElectricityBillCalculator extends JFrame implements ActionListener {

    private JTextField nameField;
    private JTextField unitsField;
    private JLabel amountLabel;
    private JLabel customerLabel;
    private JTextArea breakdownArea;
    private JButton calculateButton;
    private JButton clearButton;

    private final Color NAVY = new Color(15, 23, 42);
    private final Color TEAL = new Color(13, 148, 136);
    private final Color LIGHT = new Color(248, 250, 252);

    public ElectricityBillCalculator() {
        setTitle("PowerCalc - Electricity Bill Calculator");
        setSize(760, 500);
        setMinimumSize(new Dimension(680, 450));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBackground(NAVY);
        mainPanel.setBorder(new EmptyBorder(22, 24, 18, 24));

        // Header
        GradientPanel header = new GradientPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(16, 22, 16, 22));
        header.setPreferredSize(new Dimension(700, 105));

        JLabel brandLabel = new JLabel("POWER CALC");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 12));
        brandLabel.setForeground(new Color(204, 251, 241));

        JLabel headingLabel = new JLabel("Electricity Bill Calculator");
        headingLabel.setFont(new Font("Arial", Font.BOLD, 25));
        headingLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Calculate your monthly electricity cost easily");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(Color.WHITE);

        header.add(brandLabel);
        header.add(Box.createVerticalStrut(5));
        header.add(headingLabel);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitleLabel);

        // Main content: input card and result card
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        contentPanel.setOpaque(false);

        // Input card
        RoundedPanel inputCard = new RoundedPanel(LIGHT, 22);
        inputCard.setLayout(new BoxLayout(inputCard, BoxLayout.Y_AXIS));
        inputCard.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel inputTitle = new JLabel("CUSTOMER DETAILS");
        inputTitle.setFont(new Font("Arial", Font.BOLD, 13));
        inputTitle.setForeground(new Color(100, 116, 139));
        inputTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = createTextField("Enter customer name");
        unitsField = createTextField("Example: 250");

        inputCard.add(inputTitle);
        inputCard.add(Box.createVerticalStrut(22));
        inputCard.add(createFieldGroup("Customer Name", nameField));
        inputCard.add(Box.createVerticalStrut(18));
        inputCard.add(createFieldGroup("Units Consumed", unitsField));
        inputCard.add(Box.createVerticalStrut(24));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setOpaque(false);
        calculateButton = createButton("Calculate Bill", TEAL, Color.WHITE);
        clearButton = createButton("Clear", new Color(226, 232, 240), NAVY);
        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);
        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputCard.add(buttonPanel);

        // Result card
        RoundedPanel resultCard = new RoundedPanel(new Color(30, 41, 59), 22);
        resultCard.setLayout(new BoxLayout(resultCard, BoxLayout.Y_AXIS));
        resultCard.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel resultTitle = new JLabel("YOUR BILL SUMMARY");
        resultTitle.setFont(new Font("Arial", Font.BOLD, 13));
        resultTitle.setForeground(new Color(148, 163, 184));
        resultTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        amountLabel = new JLabel("Rs. 0.00");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 30));
        amountLabel.setForeground(new Color(94, 234, 212));
        amountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        customerLabel = new JLabel("Enter your details to calculate the bill.");
        customerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        customerLabel.setForeground(Color.WHITE);
        customerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        breakdownArea = new JTextArea(5, 20);
        breakdownArea.setText("Bill details will appear here.");
        breakdownArea.setFont(new Font("Arial", Font.PLAIN, 12));
        breakdownArea.setForeground(new Color(203, 213, 225));
        breakdownArea.setBackground(new Color(30, 41, 59));
        breakdownArea.setEditable(false);
        breakdownArea.setLineWrap(true);
        breakdownArea.setWrapStyleWord(true);
        breakdownArea.setFocusable(false);
        breakdownArea.setBorder(null);
        breakdownArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        resultCard.add(resultTitle);
        resultCard.add(Box.createVerticalStrut(14));
        resultCard.add(amountLabel);
        resultCard.add(Box.createVerticalStrut(12));
        resultCard.add(customerLabel);
        resultCard.add(Box.createVerticalStrut(16));
        resultCard.add(new JSeparator());
        resultCard.add(Box.createVerticalStrut(12));
        resultCard.add(breakdownArea);

        contentPanel.add(inputCard);
        contentPanel.add(resultCard);

        JLabel footerLabel = new JLabel(
            "Sample tariff: First 100 units Rs. 1.50 | Next 100 Rs. 2.50 | Above 200 Rs. 4.00");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        footerLabel.setForeground(new Color(148, 163, 184));
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);
        setContentPane(mainPanel);
    }

    private JPanel createFieldGroup(String title, JTextField field) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(30, 41, 59));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(field);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JTextField createTextField(String hint) {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(new Color(30, 41, 59));
        field.setBackground(Color.WHITE);
        field.setToolTipText(hint);
        field.setBorder(new LineBorder(new Color(203, 213, 225), 1, true));
        field.setPreferredSize(new Dimension(240, 38));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return field;
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 10, 11, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == calculateButton) {
            calculateBill();
        } else if (event.getSource() == clearButton) {
            clearFields();
        }
    }

    private void calculateBill() {
        String customerName = nameField.getText().trim();
        String unitsText = unitsField.getText().trim();

        if (customerName.length() == 0 || unitsText.length() == 0) {
            JOptionPane.showMessageDialog(this,
                "Please enter customer name and units consumed.",
                "Missing Details", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int units = Integer.parseInt(unitsText);

            if (units < 0) {
                JOptionPane.showMessageDialog(this,
                    "Units cannot be negative.",
                    "Invalid Units", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double firstSlab = Math.min(units, 100) * 1.50;
            double secondSlab = Math.max(0, Math.min(units - 100, 100)) * 2.50;
            double thirdSlab = Math.max(0, units - 200) * 4.00;
            double total = firstSlab + secondSlab + thirdSlab;

            DecimalFormat format = new DecimalFormat("0.00");
            amountLabel.setText("Rs. " + format.format(total));
            customerLabel.setText("Customer: " + customerName + " | Units: " + units);

            breakdownArea.setText(
                "First 100 units:       Rs. " + format.format(firstSlab) + "\n" +
                "Next 100 units:        Rs. " + format.format(secondSlab) + "\n" +
                "Above 200 units:       Rs. " + format.format(thirdSlab) + "\n\n" +
                "TOTAL BILL:            Rs. " + format.format(total));

        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(this,
                "Please enter units as a whole number, for example 250.",
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
            unitsField.requestFocus();
        }
    }

    private void clearFields() {
        nameField.setText("");
        unitsField.setText("");
        amountLabel.setText("Rs. 0.00");
        customerLabel.setText("Enter your details to calculate the bill.");
        breakdownArea.setText("Bill details will appear here.");
        nameField.requestFocus();
    }

    // Rounded card panel
    private static class RoundedPanel extends JPanel {
        private Color panelColor;
        private int cornerRadius;

        RoundedPanel(Color color, int radius) {
            panelColor = color;
            cornerRadius = radius;
            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(panelColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                             cornerRadius, cornerRadius);
            g2.dispose();
        }
    }

    // Gradient header panel
    private static class GradientPanel extends JPanel {
        GradientPanel() {
            setOpaque(false);
        }

        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(13, 148, 136),
                getWidth(), getHeight(), new Color(30, 64, 175));
            g2.setPaint(gradient);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                ElectricityBillCalculator app = new ElectricityBillCalculator();
                app.setVisible(true);
            }
        });
    }
}
