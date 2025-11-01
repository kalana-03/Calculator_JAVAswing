import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener{
    JFrame frame;
    JTextField textField;
    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[9];

    JButton add, sub, mul, div, decimal, equal, delete, clear, negative;

    Font myFont = new Font("Segoe UI", Font.PLAIN, 28);
    Font displayFont = new Font("Segoe UI", Font.BOLD, 36);

    // Modern color scheme
    Color bgColor = new Color(40, 44, 52);
    Color displayBg = new Color(30, 33, 39);
    Color numberBg = new Color(137, 142, 151);
    Color operatorBg = new Color(255, 149, 0);
    Color specialBg = new Color(90, 94, 102);
    Color textColor = Color.WHITE;

    double num1= 0, num2 = 0, result = 0;
    char operator;

    Calculator(){
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 550);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgColor);

        textField = new JTextField();
        textField.setBounds(50, 25, 300, 50);
        textField.setFont(displayFont);
        textField.setEditable(false);
        textField.setBackground(displayBg);
        textField.setForeground(textColor);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("×");
        div = new JButton("÷");
        decimal = new JButton(".");
        equal = new JButton("=");
        delete = new JButton("DEL");
        clear = new JButton("AC");
        negative = new JButton("(-)");

        functionButtons[0] = add;
        functionButtons[1] = sub;
        functionButtons[2] = mul;
        functionButtons[3] = div;
        functionButtons[4] = decimal;
        functionButtons[5] = equal;
        functionButtons[6] = delete;
        functionButtons[7] = clear;
        functionButtons[8] = negative;

        for(int i = 0; i < 9; i++){
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
            functionButtons[i].setBorderPainted(false);
            functionButtons[i].setForeground(textColor);

            // Color coding for different button types
            if(i < 4) { // Operators
                functionButtons[i].setBackground(operatorBg);
            } else if(i == 5) { // Equal button
                functionButtons[i].setBackground(operatorBg);
            } else { // Special functions
                functionButtons[i].setBackground(specialBg);
            }
        }

        for(int i = 0; i < 10; i++){
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
            numberButtons[i].setBackground(numberBg);
            numberButtons[i].setForeground(textColor);
            numberButtons[i].setBorderPainted(false);
        }

        // Decimal button styling
        decimal.setBackground(numberBg);

        negative.setBounds(50, 430, 100, 50);
        delete.setBounds(150, 430, 100, 50);
        clear.setBounds(250, 430, 100, 50);

        JPanel panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));
        panel.setBackground(bgColor);

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(add);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(sub);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mul);
        panel.add(decimal);
        panel.add(numberButtons[0]);
        panel.add(equal);
        panel.add(div);

        frame.add(panel);
        frame.add(negative);
        frame.add(delete);
        frame.add(clear);
        frame.add(textField);
        frame.setVisible(true);
    }

    public static void main(String[] args){
        Calculator calc = new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for(int i=0; i<10; i++){
            if(e.getSource() == numberButtons[i]){
                textField.setText(textField.getText().concat(String.valueOf(i)));
            }
        }
        if(e.getSource() == decimal){
            textField.setText(textField.getText().concat("."));
        }
        if(e.getSource() == add){
            num1 = Double.parseDouble(textField.getText());
            operator = '+';
            textField.setText("");
        }
        if(e.getSource() == sub){
            num1 = Double.parseDouble(textField.getText());
            operator = '-';
            textField.setText("");
        }
        if(e.getSource() == mul){
            num1 = Double.parseDouble(textField.getText());
            operator = '*';
            textField.setText("");
        }
        if(e.getSource() == div){
            num1 = Double.parseDouble(textField.getText());
            operator = '/';
            textField.setText("");
        }
        if(e.getSource()== equal){
            num2 = Double.parseDouble(textField.getText());

            switch(operator){
                case'+':
                    result = num1 + num2;
                    break;
                case'-':
                    result = num1 - num2;
                    break;
                case'*':
                    result = num1 * num2;
                    break;
                case'/':
                    result = num1 / num2;
                    break;
            }
            textField.setText(String.valueOf(result));
            num1 = result;
        }

        if(e.getSource() == clear) {
            textField.setText("");
        }
        if(e.getSource() == delete) {
            String string = textField.getText();
            textField.setText("");
            for(int i=0; i<string.length()-1; i++){
                textField.setText(textField.getText()+string.charAt(i));
            }
        }
        if(e.getSource() == negative) {
            double temp = Double.parseDouble(textField.getText());
            temp *= -1;
            textField.setText(String.valueOf(temp));
        }
    }
}

