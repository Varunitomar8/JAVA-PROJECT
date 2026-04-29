

// ReportPanel.java
import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {
    public ReportPanel() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        
        JLabel title = new JLabel("Reports", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        add(title);
    }
}

