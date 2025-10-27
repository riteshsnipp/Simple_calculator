import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ResponsiveCalculator extends JFrame implements ActionListener {

    private JTextField textField;
    private JButton[] numberButtons = new JButton[10];
    private JButton[] functionButtons = new JButton[8];
    private JButton addButton, subButton, mulButton, divButton;
    private JButton decButton, equButton, delButton, clrButton;

    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public ResponsiveCalculator() {
        setTitle("Responsive Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Flexible layout
        setMinimumSize(new Dimension(350, 400));

        // === Display field ===
        textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 150));
        textField.setEditable(false);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField, BorderLayout.NORTH);

        // === Create function buttons ===
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("Clr");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;

        for (JButton btn : functionButtons) {
            btn.addActionListener(this);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
        }

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 22));
        }

        // === Number pad layout (auto resizes) ===
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 10, 10));
        buttonPanel.add(numberButtons[1]);
        buttonPanel.add(numberButtons[2]);
        buttonPanel.add(numberButtons[3]);
        buttonPanel.add(addButton);
        buttonPanel.add(numberButtons[4]);
        buttonPanel.add(numberButtons[5]);
        buttonPanel.add(numberButtons[6]);
        buttonPanel.add(subButton);
        buttonPanel.add(numberButtons[7]);
        buttonPanel.add(numberButtons[8]);
        buttonPanel.add(numberButtons[9]);
        buttonPanel.add(mulButton);
        buttonPanel.add(decButton);
        buttonPanel.add(numberButtons[0]);
        buttonPanel.add(equButton);
        buttonPanel.add(divButton);

        add(buttonPanel, BorderLayout.CENTER);

        // === Bottom panel for Del and Clr ===
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        bottomPanel.add(delButton);
        bottomPanel.add(clrButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
        pack(); // fit to components
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textField.setText(textField.getText().concat(String.valueOf(i)));
                return;
            }
        }

        if (e.getSource() == decButton)
            textField.setText(textField.getText().concat("."));

        if (e.getSource() == addButton) {
            num1 = getNumber();
            operator = '+';
            clearField();
        } else if (e.getSource() == subButton) {
            num1 = getNumber();
            operator = '-';
            clearField();
        } else if (e.getSource() == mulButton) {
            num1 = getNumber();
            operator = '*';
            clearField();
        } else if (e.getSource() == divButton) {
            num1 = getNumber();
            operator = '/';
            clearField();
        } else if (e.getSource() == equButton) {
            num2 = getNumber();
            calculate();
        } else if (e.getSource() == clrButton) {
            textField.setText("");
        } else if (e.getSource() == delButton) {
            String text = textField.getText();
            if (!text.isEmpty())
                textField.setText(text.substring(0, text.length() - 1));
        }
    }

    private double getNumber() {
        String text = textField.getText();
        return text.isEmpty() ? 0 : Double.parseDouble(text);
    }

    private void clearField() {
        textField.setText("");
    }

    private void calculate() {
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': result = num2 != 0 ? num1 / num2 : 0; break;
        }
        textField.setText(String.valueOf(result));
        num1 = result;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ResponsiveCalculator::new);
    }
}