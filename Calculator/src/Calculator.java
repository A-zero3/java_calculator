import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int boardWidth = 400;
    int boardHeight = 600;

    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGrey = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(225, 149, 0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();
    
    double num1 = 0;
    double num2 = 0;
    String operator = "";
    boolean startNewNumber = true;

    Calculator() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    if (getModel().isPressed()) {
                        g2.setColor(getBackground().darker());
                    } else {
                        g2.setColor(getBackground());
                    }
                    
                    g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
                    g2.dispose();
                    
                    super.paintComponent(g);
                }
            };
            
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);
            button.setOpaque(false);
            
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(customDarkGrey);
                button.setForeground(Color.white);
            }
            
            buttonsPanel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    
                    
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("=")) {
                            if (!operator.isEmpty()) {
                                num2 = Double.parseDouble(displayLabel.getText());
                                double result = calculate(num1, num2, operator);
                                displayLabel.setText(formatResult(result));
                                operator = "";
                                startNewNumber = true;
                            }
                        } else {
                            num1 = Double.parseDouble(displayLabel.getText());
                            operator = buttonValue;
                            startNewNumber = true;
                        }
                    }
                    
                    else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("AC")) {
                            displayLabel.setText("0");
                            num1 = 0;
                            num2 = 0;
                            operator = "";
                            startNewNumber = true;
                        } else if (buttonValue.equals("+/-")) {
                            double current = Double.parseDouble(displayLabel.getText());
                            displayLabel.setText(formatResult(-current));
                        } else if (buttonValue.equals("%")) {
                            double current = Double.parseDouble(displayLabel.getText());
                            displayLabel.setText(formatResult(current / 100));
                        }
                    }
                    
                    else {
                        if (buttonValue.equals(".")) {
                            if (startNewNumber) {
                                displayLabel.setText("0.");
                                startNewNumber = false;
                            } else if (!displayLabel.getText().contains(".")) {
                                displayLabel.setText(displayLabel.getText() + ".");
                            }
                        } else if (buttonValue.equals("√")) {
                            double current = Double.parseDouble(displayLabel.getText());
                            displayLabel.setText(formatResult(Math.sqrt(current)));
                            startNewNumber = true;
                        } else if ("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText().equals("0") || startNewNumber) {
                                displayLabel.setText(buttonValue);
                                startNewNumber = false;
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
        }
    }

    private double calculate(double n1, double n2, String op) {
        switch (op) {
            case "+":
                return n1 + n2;
            case "-":
                return n1 - n2;
            case "×":
                return n1 * n2;
            case "÷":
                return n2 != 0 ? n1 / n2 : 0;
            default:
                return n2;
        }
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}