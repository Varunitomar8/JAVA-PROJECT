import javax.swing.*;
import java.awt.*;

public class BudgetPanel extends JPanel {

    public BudgetPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Title
        JLabel title = new JLabel("Budget Management", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        add(title, BorderLayout.NORTH);

        // Budget Cards Grid
        JPanel grid = new JPanel(new GridLayout(2, 3, 25, 25));
        grid.setBackground(FinTrackColors.SECONDARY_BG);
        grid.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        String[] categories = {"Food", "Medical", "Electricity", "Travel", "Entertainment", "Other"};
        Color[] statusColors = {FinTrackColors.WARNING, FinTrackColors.SUCCESS, FinTrackColors.SUCCESS, 
                               FinTrackColors.DANGER, FinTrackColors.SUCCESS, FinTrackColors.SUCCESS};

        for (int i = 0; i < categories.length; i++) {
            grid.add(createBudgetCard(categories[i], statusColors[i]));
        }

        add(grid, BorderLayout.CENTER);
    }

    private JPanel createBudgetCard(String category, Color statusColor) {
        JPanel card = createGlassPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(300, 200));

        // Category
        JLabel catLabel = new JLabel(category, SwingConstants.CENTER);
        catLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        catLabel.setForeground(FinTrackColors.TEXT_PRIMARY);
        catLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Budget info
        JLabel budgetLabel = new JLabel("₹5,000", SwingConstants.CENTER);
        budgetLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        budgetLabel.setForeground(statusColor);
        budgetLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Progress
        JProgressBar progress = new JProgressBar();
        progress.setValue((int)(Math.random() * 100));
        progress.setBackground(FinTrackColors.CARD_BG);
        progress.setForeground(statusColor);
        progress.setStringPainted(true);
        progress.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        progress.setAlignmentX(Component.CENTER_ALIGNMENT);
        progress.setPreferredSize(new Dimension(250, 25));

        // Spent
        JLabel spentLabel = new JLabel("₹3,250 spent (65%)", SwingConstants.CENTER);
        spentLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        spentLabel.setForeground(FinTrackColors.TEXT_SECONDARY);
        spentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalGlue());
        card.add(catLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(budgetLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(progress);
        card.add(Box.createVerticalStrut(10));
        card.add(spentLabel);
        card.add(Box.createVerticalGlue());

        return card;
    }

    private JPanel createGlassPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 0, 0, 15));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 30), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }
}