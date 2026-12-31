
import javax.swing.*;
import java.awt.*;

import gui.SidebarPanel;
import gui.HeaderPanel;
import gui.DashboardPanel;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Student Expense Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        SidebarPanel sidebar = new SidebarPanel();
        add(sidebar, BorderLayout.WEST);

        // Main content
        JPanel mainContent = new JPanel(new BorderLayout());

        HeaderPanel header = new HeaderPanel();
        DashboardPanel dashboard = new DashboardPanel();

        mainContent.add(header, BorderLayout.NORTH);
        mainContent.add(dashboard, BorderLayout.CENTER);

        add(mainContent, BorderLayout.CENTER);

    }
}
