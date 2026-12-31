package gui;

import javax.swing.*;
import java.awt.*;

public class SidebarPanel extends JPanel {

    public SidebarPanel() {

        setPreferredSize(new Dimension(230, 700));
        setBackground(new Color(31, 59, 47));
        setLayout(new BorderLayout());

        // Logo and application name
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(31, 59, 47));
        logoPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 15, 30, 15)
        );

        JLabel logo = new JLabel(
            "<html><center>STUDENT<br>EXPENSE TRACKER</center></html>"
        );

        logo.setFont(new Font("Arial", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);

        logoPanel.add(logo);

        // Navigation menu
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(31, 59, 47));
        menuPanel.setLayout(new GridLayout(5, 1, 0, 15));
        menuPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

        String[] menus = {
            "Dashboard",
            "Transactions",
            "Records",
            "Reports",
            "Settings"
        };

        for (String menu : menus) {

            JButton button = new JButton(menu);

            button.setFont(new Font("Arial", Font.BOLD, 15));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(48, 78, 62));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            menuPanel.add(button);
        }

        add(logoPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);
    }
}
