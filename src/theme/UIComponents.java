package theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public final class UIComponents {

    public static JPanel card() {
        JPanel panel = new JPanel();
        panel.setBackground(Theme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1, true),
                new EmptyBorder(24, 28, 24, 28)
        ));
        return panel;
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_TITLE);
        label.setForeground(Theme.TEXT_PRIMARY);
        return label;
    }

    public static JLabel subtitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_BODY);
        label.setForeground(Theme.TEXT_SECONDARY);
        return label;
    }

    public static JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_BODY);
        label.setForeground(Theme.TEXT_PRIMARY);
        return label;
    }

    public static JTextField textField() {
        JTextField field = new JTextField();
        field.setFont(Theme.FONT_BODY);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));
        return field;
    }

    public static JPasswordField passwordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(Theme.FONT_BODY);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1, true),
                new EmptyBorder(10, 14, 10, 14)
        ));
        return field;
    }

    public static JButton primaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(Theme.FONT_BUTTON);
        button.setForeground(Color.WHITE);
        button.setBackground(Theme.PRIMARY);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(12, 24, 12, 24));
        return button;
    }

    public static JButton secondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(Theme.FONT_BUTTON);
        button.setForeground(Theme.TEXT_PRIMARY);
        button.setBackground(Theme.SURFACE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(Theme.BORDER, 1, true));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.BORDER, 1, true),
                new EmptyBorder(11, 23, 11, 23)
        ));
        return button;
    }

    public static JButton sidebarButton(String text, boolean active) {
        JButton button = new JButton(text);
        button.setFont(Theme.FONT_SIDEBAR);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(14, 20, 14, 20));
        if (active) {
            button.setBackground(Theme.SIDEBAR_ACTIVE);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(Theme.SIDEBAR);
            button.setForeground(Theme.TEXT_ON_DARK);
        }
        return button;
    }

    public static void styleTable(JTable table) {
        table.setFont(Theme.FONT_BODY);
        table.setRowHeight(42);
        table.setShowVerticalLines(false);
        table.setGridColor(Theme.BORDER);
        table.setSelectionBackground(Theme.PRIMARY_LIGHT);
        table.setSelectionForeground(Theme.TEXT_PRIMARY);
        table.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = table.getTableHeader();
        header.setFont(Theme.FONT_SUBHEADING);
        header.setBackground(Theme.BACKGROUND);
        header.setForeground(Theme.TEXT_PRIMARY);
        header.setBorder(new LineBorder(Theme.BORDER));
        header.setPreferredSize(new Dimension(header.getWidth(), 44));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setBorder(new EmptyBorder(0, 16, 0, 16));
        table.setDefaultRenderer(Object.class, renderer);
    }

    public static JPanel statCard(String label, String value, Color accent) {
        JPanel card = card();
        card.setLayout(new BorderLayout(0, 8));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(accent);

        JLabel nameLabel = new JLabel(label);
        nameLabel.setFont(Theme.FONT_BODY);
        nameLabel.setForeground(Theme.TEXT_SECONDARY);

        card.add(valueLabel, BorderLayout.NORTH);
        card.add(nameLabel, BorderLayout.CENTER);
        return card;
    }

    private UIComponents() {}
}
