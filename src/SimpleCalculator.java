import javax.swing.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton add, sub, mul, reset;

    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        l1 = new JLabel("Enter First Number:");
        l1.setBounds(30, 30, 150, 25);
        add(l1);

        l2 = new JLabel("Enter Second Number:");
        l2.setBounds(30, 70, 150, 25);
        add(l2);

        l3 = new JLabel("Result:");
        l3.setBounds(30, 110, 150, 25);
        add(l3);

        // Text fields
        t1 = new JTextField();
        t1.setBounds(180, 30, 150, 25);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(180, 70, 150, 25);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(180, 110, 150, 25);
        t3.setEditable(false);
        add(t3);

        // Buttons
        add = new JButton("Add");
        add.setBounds(30, 160, 80, 30);
        add(add);

        sub = new JButton("Sub");
        sub.setBounds(120, 160, 80, 30);
        add(sub);

        mul = new JButton("Multiply");
        mul.setBounds(210, 160, 100, 30);
        add(mul);

        reset = new JButton("Reset");
        reset.setBounds(140, 200, 100, 30);
        add(reset);

        // Event handling
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        reset.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == reset) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == add)
                result = num1 + num2;
            else if (e.getSource() == sub)
                result = num1 - num2;
            else if (e.getSource() == mul)
                result = num1 * num2;

            t3.setText(String.valueOf(result));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator().setVisible(true);
    }
}
