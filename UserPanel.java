
// UserPanel.java (placeholder)
import javax.swing.*;
import java.awt.*;

public class UserPanel extends JPanel {
    public UserPanel() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        
        JLabel title = new JLabel("User Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        add(title);
    }
}