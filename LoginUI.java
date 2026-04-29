import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginUI extends JPanel {
    private MainFrame mainFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;

    public LoginUI(MainFrame frame) {
        this.mainFrame = frame;
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        setBackground(FinTrackColors.PRIMARY_BG);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title
        JLabel titleLabel = new JLabel("FinTrack Pro", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        titleLabel.setForeground(FinTrackColors.ACCENT_PRIMARY);
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Household Expense Management System", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(FinTrackColors.TEXT_SECONDARY);
        gbc.gridy = 1;
        add(subtitleLabel, gbc);

        // Login Form Panel
        JPanel formPanel = createGlassPanel();
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(formPanel, gbc);

        setPreferredSize(new Dimension(500, 400));
    }

    private JPanel createGlassPanel() {
        JPanel glassPanel = new JPanel(new GridBagLayout());
        glassPanel.setBackground(new Color(0, 0, 0, 20));
        glassPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        glassPanel.setPreferredSize(new Dimension(400, 300));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username
        JLabel usernameLabel = createLabel("Username");
        gbc.gridy = 0;
        glassPanel.add(usernameLabel, gbc);

        usernameField = createTextField();
        gbc.gridy = 1;
        glassPanel.add(usernameField, gbc);

        // Password
        JLabel passwordLabel = createLabel("Password");
        gbc.gridy = 2;
        glassPanel.add(passwordLabel, gbc);

        passwordField = createPasswordField();
        gbc.gridy = 3;
        glassPanel.add(passwordField, gbc);

        // Role
        JLabel roleLabel = createLabel("Role");
        gbc.gridy = 4;
        glassPanel.add(roleLabel, gbc);

        roleComboBox = createRoleComboBox();
        gbc.gridy = 5;
        glassPanel.add(roleComboBox, gbc);

        // Login Button
        JButton loginButton = createLoginButton();
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 0, 0);
        glassPanel.add(loginButton, gbc);

        return glassPanel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(FinTrackColors.TEXT_PRIMARY);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 45));
        styleField(field);
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 45));
        styleField(field);
        return field;
    }

    private JComboBox<String> createRoleComboBox() {
        String[] roles = {"User", "Admin"};
        JComboBox<String> comboBox = new JComboBox<>(roles);
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBox.setPreferredSize(new Dimension(300, 45));
        styleComboBox(comboBox);
        return comboBox;
    }

    private JButton createLoginButton() {
        JButton button = new JButton("Login");
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(FinTrackColors.ACCENT_PRIMARY);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(300, 50));
        button.setFocusPainted(false);
        button.addActionListener(e -> handleLogin());
        styleButton(button);
        return button;
    }

    private void styleField(JTextField field) {
        field.setBackground(FinTrackColors.CARD_BG);
        field.setForeground(FinTrackColors.TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FinTrackColors.TEXT_SECONDARY, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setCaretColor(FinTrackColors.ACCENT_PRIMARY);
    }

    private void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setBackground(FinTrackColors.CARD_BG);
        comboBox.setForeground(FinTrackColors.TEXT_PRIMARY);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FinTrackColors.TEXT_SECONDARY, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
    }

    private void styleButton(JButton button) {
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(FinTrackColors.GRADIENT_START);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(FinTrackColors.ACCENT_PRIMARY);
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String role = (String) roleComboBox.getSelectedItem();

        // Simple authentication (in production, use proper auth)
        if ((username.equals("admin") && password.equals("admin123")) ||
            (username.equals("user") && password.equals("user123"))) {
            
            boolean isAdmin = role.equals("Admin") || username.equals("admin");
            mainFrame.showDashboard(username, isAdmin);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}