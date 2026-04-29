import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {
    private MainFrame mainFrame;
    private JLabel userLabel;
    private JButton profileBtn, logoutBtn;

    public HeaderPanel(MainFrame frame) {
        this.mainFrame = frame;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, FinTrackColors.CARD_BG));
        setPreferredSize(new Dimension(0, 80));

        // Left - Welcome
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(FinTrackColors.SECONDARY_BG);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));

        userLabel = new JLabel("Welcome, User");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        userLabel.setForeground(FinTrackColors.TEXT_PRIMARY);
        leftPanel.add(userLabel);
        add(leftPanel, BorderLayout.WEST);

        // Right - Profile & Logout
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(FinTrackColors.SECONDARY_BG);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));

        profileBtn = createIconButton("👤", "Profile");
        logoutBtn = createActionButton("Logout", Color.WHITE, FinTrackColors.DANGER);

        rightPanel.add(profileBtn);
        rightPanel.add(Box.createHorizontalStrut(20));
        rightPanel.add(logoutBtn);

        add(rightPanel, BorderLayout.EAST);
    }

    private JButton createIconButton(String icon, String tooltip) {
        JButton button = new JButton(icon);
        button.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        button.setBackground(FinTrackColors.SECONDARY_BG);
        button.setForeground(FinTrackColors.TEXT_PRIMARY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(50, 50));
        return button;
    }

    private JButton createActionButton(String text, Color fg, Color bg) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FinTrackColors.TEXT_SECONDARY, 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> mainFrame.showLogin());
        return button;
    }

    public void updateUserInfo(String username, boolean isAdmin) {
        String role = isAdmin ? "Admin" : "User";
        userLabel.setText("Welcome, " + username + " (" + role + ")");
    }
}