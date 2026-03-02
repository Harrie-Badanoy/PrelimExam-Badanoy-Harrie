// BADANOY, HARRIE
// DIT-2ND YEAR
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    double firstNumber = 0;
    String operator = "";
    boolean newInput = true;

    String[] buttons = {
            "9","8","7","รท",
            "6","5","4","x",
            "3","2","1","-",
            "C","0",".","+"
    };

    JButton equalButton;

    public Calculator() {
        setTitle("Calculator");
        setSize(300, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        equalButton = new JButton("=");
        equalButton.setFont(new Font("Arial", Font.BOLD, 20));
        equalButton.addActionListener(this);
        add(equalButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if (input.matches("[0-9.]")) {
            if (newInput) {
                display.setText("");
                newInput = false;
            }
            display.setText(display.getText() + input);
        }

        else if (input.matches("[+\\-*/]")) {
            firstNumber = Double.parseDouble(display.getText());
            operator = input;
            newInput = true;
        }

        else if (input.equals("=")) {
            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    result = firstNumber / secondNumber;
                    break;
            }

            display.setText(String.valueOf(result));
            newInput = true;
        }

        else if (input.equals("C")) {
            display.setText("0");
            firstNumber = 0;
            operator = "";
            newInput = true;
        }
    }
}