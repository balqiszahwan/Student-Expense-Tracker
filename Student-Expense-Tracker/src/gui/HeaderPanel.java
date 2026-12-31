
package gui;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {

    public HeaderPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 240));

        setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        // Page title
        JLabel title = new JLabel("Dashboard");

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(31, 59, 47));

        // Welcome message
        JLabel welcome = new JLabel("Welcome, Student!");

        welcome.setFont(new Font("Arial", Font.PLAIN, 14));
        welcome.setForeground(Color.GRAY);

        add(title, BorderLayout.WEST);
        add(welcome, BorderLayout.EAST);
    }
}
