import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private JLabel totalIncome, totalExpenses, balance;
    private JProgressBar budgetProgress;

    public DashboardPanel() {
        initUI();
        updateStats();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Stats Cards Row
        JPanel statsRow = new JPanel(new GridLayout(1, 3, 30, 0));
        statsRow.setBackground(FinTrackColors.SECONDARY_BG);
        statsRow.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        statsRow.add(createStatCard("Total Income", "₹45,000", FinTrackColors.SUCCESS));
        statsRow.add(createStatCard("Total Expenses", "₹32,500", FinTrackColors.DANGER));
        statsRow.add(createStatCard("Remaining", "₹12,500", FinTrackColors.ACCENT_PRIMARY));

        add(statsRow, BorderLayout.NORTH);

        // Budget Overview
        JPanel budgetPanel = createGlassPanel();
        budgetPanel.setLayout(new BorderLayout());
        budgetPanel.setPreferredSize(new Dimension(0, 300));

        JLabel budgetTitle = new JLabel("Budget Overview", SwingConstants.LEFT);
        budgetTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        budgetTitle.setForeground(FinTrackColors.TEXT_PRIMARY);
        budgetTitle.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));

        budgetProgress = new JProgressBar(0, 100);
        budgetProgress.setValue(65);
        budgetProgress.setStringPainted(true);
        styleProgressBar(budgetProgress);

        budgetPanel.add(budgetTitle, BorderLayout.NORTH);
        budgetPanel.add(budgetProgress, BorderLayout.SOUTH);

        add(budgetPanel, BorderLayout.CENTER);

        // Recent Expenses Table (placeholder)
        add(createRecentExpensesPanel(), BorderLayout.SOUTH);
    }

    private JPanel createStatCard(String title, String amount, Color accentColor) {
        JPanel card = createGlassPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(350, 150));
        card.setMaximumSize(new Dimension(350, 150));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLabel.setForeground(FinTrackColors.TEXT_SECONDARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        amountLabel.setForeground(accentColor);
        amountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalGlue());
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(amountLabel);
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

    private void styleProgressBar(JProgressBar progressBar) {
        progressBar.setBackground(FinTrackColors.CARD_BG);
        progressBar.setForeground(FinTrackColors.WARNING);
        progressBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FinTrackColors.TEXT_SECONDARY, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        progressBar.setString("65% of ₹50,000 used");
    }

    private JPanel createRecentExpensesPanel() {
        JPanel panel = createGlassPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(0, 200));

        JLabel title = new JLabel("Recent Expenses", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(25, 25, 15, 25));

        // Placeholder table
        String[] columns = {"Date", "Category", "Amount", "Payment"};
        Object[][] data = {
            {"2024-01-15", "Food", "₹850", "UPI"},
            {"2024-01-14", "Travel", "₹2,300", "Card"},
            {"2024-01-13", "Medical", "₹1,200", "Cash"}
        };

        JTable table = new JTable(data, columns);
        table.setBackground(FinTrackColors.SECONDARY_BG);
        table.setForeground(FinTrackColors.TEXT_PRIMARY);
        table.setGridColor(FinTrackColors.TEXT_SECONDARY);
        table.setSelectionBackground(FinTrackColors.ACCENT_PRIMARY);

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    private void updateStats() {
        // Update with real data in full implementation
    }
}