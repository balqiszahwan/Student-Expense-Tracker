
package gui;

import javax.swing.*;
import java.awt.*;

public class ProfileDialog extends JDialog {

    public ProfileDialog(JFrame parent) {

        super(parent, "Student Profile", true);

        setSize(400, 350);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(Theme.BACKGROUND);
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("My Profile", SwingConstants.CENTER);
        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.DARK_GREEN);

        JLabel name = new JLabel("Student Name: Student");
        JLabel email = new JLabel("Email: student@email.com");
        JLabel role = new JLabel("Role: University Student");

        name.setFont(Theme.NORMAL_FONT);
        email.setFont(Theme.NORMAL_FONT);
        role.setFont(Theme.NORMAL_FONT);

        panel.add(title);
        panel.add(name);
        panel.add(email);
        panel.add(role);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        add(panel, BorderLayout.CENTER);
        add(closeButton, BorderLayout.SOUTH);
    }
}
