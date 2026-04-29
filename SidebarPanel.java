import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SidebarPanel extends JPanel {
    private MainFrame mainFrame;
    private JPanel navContainer;
    private JButton[] navButtons;
    private String[] navItems = {
        "Dashboard", "Profile", "Expenses", "Budget", 
        "Records", "Reports", "Settings"
    };
    private String[] panelNames = {
        "DASHBOARD", "PROFILE", "EXPENSES", "BUDGET",
        "RECORDS", "REPORTS", "SETTINGS"
    };
    private boolean isAdmin;

    public SidebarPanel(MainFrame frame) {
        this.mainFrame = frame;
        isAdmin = false;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.PRIMARY_BG);
        setPreferredSize(new Dimension(280, 0));

        // Logo/Header
        JPanel header = new JPanel();
        header.setBackground(FinTrackColors.SECONDARY_BG);
        header.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("FinTrack", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setForeground(FinTrackColors.ACCENT_PRIMARY);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("Pro", SwingConstants.CENTER);
        tagline.setFont(new Font("Segoe UI", Font.BOLD, 28));
        tagline.setForeground(FinTrackColors.TEXT_SECONDARY);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(logo);
        header.add(Box.createVerticalStrut(5));
        header.add(tagline);
        add(header, BorderLayout.NORTH);

        // Navigation
        navContainer = new JPanel();
        navContainer.setBackground(FinTrackColors.PRIMARY_BG);
        navContainer.setLayout(new BoxLayout(navContainer, BoxLayout.Y_AXIS));
        navContainer.setBorder(BorderFactory.createEmptyBorder(10, 20, 40, 20));

        createNavButtons();
        add(navContainer, BorderLayout.CENTER);

        // Logout
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoutPanel.setBackground(FinTrackColors.PRIMARY_BG);
        JButton logoutBtn = createNavButton("Logout", "LOGOUT", true);
        logoutPanel.add(logoutBtn);
        add(logoutPanel, BorderLayout.SOUTH);
    }

    private void createNavButtons() {
        navButtons = new JButton[navItems.length];
        for (int i = 0; i < navItems.length; i++) {
            navButtons[i] = createNavButton(navItems[i], panelNames[i], false);
            navContainer.add(navButtons[i]);
            navContainer.add(Box.createVerticalStrut(8));
        }
    }

    private JButton createNavButton(String text, String panelName, boolean isLogout) {
        JButton button = new JButton("  " + getIconForItem(text) + "  " + text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setBackground(FinTrackColors.PRIMARY_BG);
        button.setForeground(FinTrackColors.TEXT_SECONDARY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setPreferredSize(new Dimension(240, 55));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isLogout) {
                    button.setBackground(FinTrackColors.CARD_BG);
                    button.setForeground(FinTrackColors.TEXT_PRIMARY);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!button.isSelected() && !isLogout) {
                    button.setBackground(FinTrackColors.PRIMARY_BG);
                    button.setForeground(FinTrackColors.TEXT_SECONDARY);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (!isLogout) {
                    setSelectedButton(button);
                    mainFrame.switchPanel(panelName);
                } else {
                    mainFrame.showLogin();
                }
            }
        });

        return button;
    }

    private String getIconForItem(String item) {
        return switch (item.toLowerCase()) {
            case "dashboard" -> "📊";
            case "profile" -> "👤";
            case "expenses" -> "💰";
            case "budget" -> "📈";
            case "records" -> "📅";
            case "reports" -> "📊";
            case "settings" -> "⚙️";
            case "logout" -> "🚪";
            default -> "📋";
        };
    }

    private void setSelectedButton(JButton selected) {
        for (JButton btn : navButtons) {
            btn.setBackground(FinTrackColors.PRIMARY_BG);
            btn.setForeground(FinTrackColors.TEXT_SECONDARY);
            btn.setSelected(false);
        }
        selected.setBackground(FinTrackColors.ACCENT_PRIMARY);
        selected.setForeground(Color.WHITE);
        selected.setSelected(true);
    }

    public void updateForRole(boolean admin) {
        this.isAdmin = admin;
        // Admin gets extra features - in full implementation, show/hide admin panels
        revalidate();
        repaint();
    }
}