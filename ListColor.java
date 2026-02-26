import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ListColor {
    public static void main(String[] args) {
        JFrame f = new JFrame("My Frame");
        f.setSize(400, 250);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        String colors[] = {"White", "Orange", "Red", "Blue"};
        JList<String> list = new JList<>(colors);
        list.setBounds(50, 30, 100, 80);

        JButton btn = new JButton("Click");
        btn.setBounds(180, 50, 80, 30);

        btn.addActionListener(e -> {
            String c = list.getSelectedValue();
            if (c != null) {
                switch (c) {
                    case "White": panel.setBackground(Color.WHITE); break;
                    case "Orange": panel.setBackground(Color.ORANGE); break;
                    case "Red": panel.setBackground(Color.RED); break;
                    case "Blue": panel.setBackground(Color.BLUE); break;
                }
            }
        });

        panel.add(list);
        panel.add(btn);
        f.add(panel);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}