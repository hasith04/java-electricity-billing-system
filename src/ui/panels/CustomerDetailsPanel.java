package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class CustomerDetailsPanel extends JPanel {
  private final DefaultTableModel model;

  public CustomerDetailsPanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel(new BorderLayout());
    header.setOpaque(false);

    JPanel titleBox = new JPanel();
    titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
    titleBox.setOpaque(false);
    titleBox.add(UIComponents.title("Customer Details"));
    titleBox.add(Box.createVerticalStrut(4));
    titleBox.add(UIComponents.subtitle("All registered electricity consumers"));

    JButton refreshBtn = UIComponents.secondaryButton("Refresh");
    refreshBtn.addActionListener(e -> loadData());
    header.add(titleBox, BorderLayout.WEST);
    header.add(refreshBtn, BorderLayout.EAST);

    String[] columns = {"Name", "Meter No", "Address", "State", "City", "Email", "Phone"};
    model = new DefaultTableModel(columns, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    JTable table = new JTable(model);
    UIComponents.styleTable(table);
    JScrollPane scroll = new JScrollPane(table);
    scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
    scroll.getViewport().setBackground(Theme.SURFACE);

    JPanel card = UIComponents.card();
    card.setLayout(new BorderLayout());
    card.add(scroll, BorderLayout.CENTER);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    actions.setOpaque(false);
    JButton printBtn = UIComponents.primaryButton("Print");
    printBtn.addActionListener(e -> {
      try {
        table.print();
      } catch (Exception ignored) {}
    });
    actions.add(printBtn);
    card.add(actions, BorderLayout.SOUTH);

    JPanel body = new JPanel(new BorderLayout(0, 20));
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(card, BorderLayout.CENTER);
    add(body, BorderLayout.CENTER);

    loadData();
  }

  private void loadData() {
    model.setRowCount(0);
    try {
      DatabaseConnection db = new DatabaseConnection();
      ResultSet rs = db.statement.executeQuery("SELECT * FROM emp");
      while (rs.next()) {
        model.addRow(new Object[]{
            rs.getString("name"),
            rs.getString("meter_number"),
            rs.getString("address"),
            rs.getString("state"),
            rs.getString("city"),
            rs.getString("email"),
            rs.getString("phone")
        });
      }
      db.close();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error loading customers: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
