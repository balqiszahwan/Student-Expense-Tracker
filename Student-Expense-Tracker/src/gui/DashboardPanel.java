
package gui;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 245, 240));

        setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Welcome section
        JLabel heading = new JLabel("Financial Overview");

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(31, 59, 47));

        // Summary cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsPanel.setBackground(new Color(245, 245, 240));

        cardsPanel.add(createCard("Total Income", "RM 2,500.00"));
        cardsPanel.add(createCard("Total Expenses", "RM 850.00"));
        cardsPanel.add(createCard("Current Balance", "RM 1,650.00"));

        JPanel content = new JPanel(new BorderLayout(0, 25));
        content.setBackground(new Color(245, 245, 240));

        content.add(heading, BorderLayout.NORTH);
        content.add(cardsPanel, BorderLayout.CENTER);

        add(content, BorderLayout.NORTH);
    }

    private JPanel createCard(String title, String amount) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 218)
                ),
                BorderFactory.createEmptyBorder(25, 20, 25, 20)
            )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        titleLabel.setForeground(Color.GRAY);

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 23));
        amountLabel.setForeground(new Color(31, 59, 47));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(amountLabel);

        return card;
    }
}
