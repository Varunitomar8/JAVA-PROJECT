import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class ExpensePanel extends JPanel {
    private JTable expenseTable;
    private DefaultListModel<String> expenseList;

    public ExpensePanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(FinTrackColors.SECONDARY_BG);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Header with Add Button
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(FinTrackColors.SECONDARY_BG);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JLabel title = new JLabel("Expenses", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);

        JButton addBtn = new JButton("➕ Add Expense");
        stylePrimaryButton(addBtn);

        header.add(title, BorderLayout.WEST);
        header.add(addBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Expense Form (Slide-in panel simulation)
        JPanel formPanel = createExpenseForm();
        add(formPanel, BorderLayout.WEST);

        // Table Panel
        JPanel tablePanel = createExpenseTable();
        add(tablePanel, BorderLayout.CENTER);
    }

    private JPanel createExpenseForm() {
        JPanel form = createGlassPanel();
        form.setPreferredSize(new Dimension(400, 0));
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 20));

        JLabel formTitle = new JLabel("New Expense", SwingConstants.CENTER);
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        formTitle.setForeground(FinTrackColors.TEXT_PRIMARY);
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Form fields
        form.add(formTitle);
        form.add(Box.createVerticalStrut(30));

        String[] categories = {"Food", "Medical", "Electricity", "Travel", "Entertainment", "Other"};
        JComboBox<String> category = new JComboBox<>(categories);
        JTextField amount = new JTextField("0.00");
        JTextField date = new JTextField("2024-01-20");
        String[] payments = {"Cash", "UPI", "Card", "Bank Transfer"};
        JComboBox<String> payment = new JComboBox<>(payments);
        JTextField description = new JTextField();

        styleFormField(category);
        styleFormField(amount);
        styleFormField(date);
        styleFormField(payment);
        styleFormField(description);

        form.add(createFormRow("Category", category));
        form.add(createFormRow("Amount", amount));
        form.add(createFormRow("Date", date));
        form.add(createFormRow("Payment", payment));
        form.add(createFormRow("Description", description));
        form.add(Box.createVerticalStrut(30));

        JButton saveBtn = new JButton("💾 Save Expense");
        stylePrimaryButton(saveBtn);
        saveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        form.add(saveBtn);

        return form;
    }

    private JPanel createFormRow(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(FinTrackColors.TEXT_PRIMARY);
        lbl.setPreferredSize(new Dimension(100, 45));
        row.add(lbl, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    private JPanel createExpenseTable() {
        JPanel panel = createGlassPanel();
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel("All Expenses", SwingConstants.LEFT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(FinTrackColors.TEXT_PRIMARY);
        title.setBorder(BorderFactory.createEmptyBorder(25, 25, 15, 25));

        // Table data
        String[] columns = {"Date", "Category", "Amount", "Payment", "Description", "Actions"};
        Object[][] data = {
            {"2024-01-20", "Food", "₹850", "UPI", "Lunch at restaurant", "Edit/Delete"},
            {"2024-01-19", "Travel", "₹2,300", "Card", "Cab to office", "Edit/Delete"},
            {"2024-01-18", "Medical", "₹1,200", "Cash", "Medicine", "Edit/Delete"}
        };

        expenseTable = new JTable(data, columns);
        expenseTable.setBackground(FinTrackColors.SECONDARY_BG);
        expenseTable.setForeground(FinTrackColors.TEXT_PRIMARY);
        expenseTable.setGridColor(new Color(50, 50, 70));
        expenseTable.setSelectionBackground(FinTrackColors.ACCENT_PRIMARY);
        expenseTable.setRowHeight(45);
        expenseTable.getTableHeader().setBackground(FinTrackColors.CARD_BG);
        expenseTable.getTableHeader().setForeground(FinTrackColors.TEXT_PRIMARY);

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(expenseTable), BorderLayout.CENTER);

        return panel;
    }

    private void styleFormField(JComponent field) {
        field.setBackground(FinTrackColors.CARD_BG);
        field.setForeground(FinTrackColors.TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(FinTrackColors.TEXT_SECONDARY, 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        field.setMaximumSize(new Dimension(250, 45));
    }

    private void stylePrimaryButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(FinTrackColors.ACCENT_PRIMARY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 50));
    }

    private JPanel createGlassPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 0, 0, 20));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 30), 1),
            BorderFactory.createEmptyBorder(1, 1, 1, 1)
        ));
        return panel;
    }
}