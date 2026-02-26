import javax.swing.*;
import java.awt.event.*;

public class MyCalc {
    public static void main(String[] args) {
        JFrame f = new JFrame("My Calc");
        f.setSize(450, 250);
        f.setLayout(null);

        JLabel l1 = new JLabel("Enter the First Number:");
        l1.setBounds(30, 30, 180, 25);
        JTextField t1 = new JTextField();
        t1.setBounds(210, 30, 80, 25);

        JLabel l2 = new JLabel("Enter the Second Number:");
        l2.setBounds(30, 70, 180, 25);
        JTextField t2 = new JTextField();
        t2.setBounds(210, 70, 80, 25);

        JLabel l3 = new JLabel("Result:");
        l3.setBounds(30, 110, 100, 25);
        JTextField t3 = new JTextField();
        t3.setBounds(210, 110, 100, 25);
        t3.setEditable(false);

        JButton add = new JButton("Add");
        JButton sub = new JButton("Subtract");
        JButton mul = new JButton("Multiply");
        JButton reset = new JButton("Reset");

        add.setBounds(310, 30, 90, 25);
        sub.setBounds(310, 60, 90, 25);
        mul.setBounds(310, 90, 90, 25);
        reset.setBounds(310, 120, 90, 25);

        ActionListener calc = e -> {
            try {
                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());
                int result = 0;

                if (e.getSource() == add) result = a + b;
                if (e.getSource() == sub) result = a - b;
                if (e.getSource() == mul) result = a * b;

                t3.setText(String.valueOf(result));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Enter valid numbers");
            }
        };

        add.addActionListener(calc);
        sub.addActionListener(calc);
        mul.addActionListener(calc);

        reset.addActionListener(e -> {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        });

        f.add(l1); f.add(t1);
        f.add(l2); f.add(t2);
        f.add(l3); f.add(t3);
        f.add(add); f.add(sub); f.add(mul); f.add(reset);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}