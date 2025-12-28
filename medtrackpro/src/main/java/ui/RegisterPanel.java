package ui;

import dao.DoctorDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {

    public RegisterPanel(MainFrame frame) {

        setLayout(new GridBagLayout());
        setOpaque(false);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Doctor Registration", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JTextField username = new JTextField(20);
        JTextField email = new JTextField(20);
        JPasswordField password = new JPasswordField(20);

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back to Login");

        c.gridx = 0; c.gridy = 0;
        add(title, c);

        c.gridy++;
        add(new JLabel("Username"), c);
        c.gridy++;
        add(username, c);

        c.gridy++;
        add(new JLabel("Email"), c);
        c.gridy++;
        add(email, c);

        c.gridy++;
        add(new JLabel("Password"), c);
        c.gridy++;
        add(password, c);

        c.gridy++;
        add(registerBtn, c);
        c.gridy++;
        add(backBtn, c);

        registerBtn.addActionListener(e -> {
            boolean ok = DoctorDAO.register(
                    username.getText(),
                    new String(password.getPassword()),
                    email.getText()
            );

            if (ok) {
                JOptionPane.showMessageDialog(this,
                        "Registration successful");
                frame.showScreen("LOGIN");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Registration failed (username may exist)");
            }
        });

        backBtn.addActionListener(e ->
                frame.showScreen("LOGIN"));
    }
}
