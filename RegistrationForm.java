import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm {
    public static void main(String[] args) {
        JFrame f = new JFrame("Registration Form");
        f.setSize(400, 500);
        f.setLayout(null);

        // Labels and TextFields
        JLabel name = new JLabel("Name:");
        name.setBounds(30, 30, 100, 25);
        JTextField tname = new JTextField();
        tname.setBounds(150, 30, 150, 25);

        JLabel email = new JLabel("Email:");
        email.setBounds(30, 70, 100, 25);
        JTextField temail = new JTextField();
        temail.setBounds(150, 70, 150, 25);

        // TextArea
        JLabel address = new JLabel("Address:");
        address.setBounds(30, 110, 100, 25);
        JTextArea ta = new JTextArea();
        JScrollPane sp = new JScrollPane(ta);
        sp.setBounds(150, 110, 150, 60);

