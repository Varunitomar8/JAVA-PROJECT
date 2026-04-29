
// AdminPanel.java
import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JPanel {
    public AdminPanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        
        JLabel title = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        add(title);
    }
}

