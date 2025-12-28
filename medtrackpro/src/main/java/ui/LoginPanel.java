package ui;

import dao.DoctorDAO;
import session.Session;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {

    public LoginPanel(MainFrame frame) {

        setLayout(new GridBagLayout());
        setOpaque(false);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("MedTrack Pro", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JTextField username = new JTextField(20);
        JPasswordField password = new JPasswordField(20);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Create new account");

        c.gridx = 0; c.gridy = 0;
        add(title, c);

        c.gridy++;
        add(new JLabel("Username"), c);
        c.gridy++;
        add(username, c);

        c.gridy++;
        add(new JLabel("Password"), c);
        c.gridy++;
        add(password, c);

        c.gridy++;
        add(loginBtn, c);
        c.gridy++;
        add(registerBtn, c);

        loginBtn.addActionListener(e -> {
            int id = DoctorDAO.login(
                    username.getText(),
                    new String(password.getPassword())
            );

            if (id != -1) {
                Session.doctorId = id;
                frame.showScreen("DASHBOARD");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password");
            }
        });

        registerBtn.addActionListener(e ->
                frame.showScreen("REGISTER"));
    }
}
