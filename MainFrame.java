import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    private LoginUI loginUI;
    private JPanel dashboardContainer;
    private SidebarPanel sidebar;
    private HeaderPanel headerPanel;
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private String currentUser;
    
    public MainFrame() {
        setTitle("🎨 FinTrack Pro - Household Expense Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        initUI();
        showLogin();
    }
    
    private void initUI() {
        setLayout(new BorderLayout());
        
        // Create dashboard container
        dashboardContainer = new JPanel(new BorderLayout());
        dashboardContainer.setBackground(FinTrackColors.PRIMARY_BG);
        
        // Header
        headerPanel = new HeaderPanel(this);
        dashboardContainer.add(headerPanel, BorderLayout.NORTH);
        
        // Sidebar
        sidebar = new SidebarPanel(this);
        dashboardContainer.add(sidebar, BorderLayout.WEST);
        
        // Content area
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(FinTrackColors.SECONDARY_BG);
        contentPanel.add(new DashboardPanel(), "DASHBOARD");
        contentPanel.add(new ProfilePanel(), "PROFILE");
        contentPanel.add(new ExpensePanel(), "EXPENSES");
        contentPanel.add(new BudgetPanel(), "BUDGET");
        contentPanel.add(new ReportPanel(), "REPORTS");
        dashboardContainer.add(contentPanel, BorderLayout.CENTER);
    }
    
    public void showLogin() {
        getContentPane().removeAll();
        loginUI = new LoginUI(this);
        add(loginUI);
        revalidate();
        repaint();
    }
    
    public void showDashboard(String username, boolean isAdmin) {
        currentUser = username;
        headerPanel.updateUserInfo(username, isAdmin);
        getContentPane().removeAll();
        add(dashboardContainer);
        cardLayout.show(contentPanel, "DASHBOARD");
        sidebar.setActiveButton("DASHBOARD");
        revalidate();
        repaint();
    }
    
    public void switchToPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
        sidebar.setActiveButton(panelName);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}