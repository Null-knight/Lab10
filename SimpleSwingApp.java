import javax.swing.*;
import java.awt.event.*;

public class SimpleSwingApp {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Simple Swing Example");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Create label
        JLabel label = new JLabel("Hello, Swing!");
        label.setBounds(100, 30, 150, 30);
        frame.add(label);

        // Create button
        JButton button = new JButton("Click Me");
        button.setBounds(90, 80, 120, 30);
        frame.add(button);

        // Button click action
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked!");
            }
        });

        // Make frame visible
        frame.setVisible(true);
    }
}