package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class LastBillPanel extends JPanel {
  private final JComboBox<String> meterCombo = new JComboBox<>();
  private final DefaultTableModel model;

  public LastBillPanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel(new BorderLayout());
    header.setOpaque(false);

    JPanel titleBox = new JPanel();
    titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
    titleBox.setOpaque(false);
    titleBox.add(UIComponents.title("Billing History"));
    titleBox.add(Box.createVerticalStrut(4));
    titleBox.add(UIComponents.subtitle("View past bills for a customer"));

    meterCombo.setPreferredSize(new Dimension(160, 40));
    loadMeters();

    JButton loadBtn = UIComponents.primaryButton("Load History");
    loadBtn.addActionListener(e -> loadHistory());

    JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
    controls.setOpaque(false);
    controls.add(UIComponents.fieldLabel("Meter:"));
    controls.add(meterCombo);
    controls.add(loadBtn);
    header.add(titleBox, BorderLayout.WEST);
    header.add(controls, BorderLayout.EAST);

    model = new DefaultTableModel(new String[]{"Month", "Units", "Amount (₹)"}, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return false;
      }
    };

    JTable table = new JTable(model);
    UIComponents.styleTable(table);
    JScrollPane scroll = new JScrollPane(table);
    scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));

    JPanel card = UIComponents.card();
    card.setLayout(new BorderLayout());
    card.add(scroll, BorderLayout.CENTER);

    JPanel body = new JPanel(new BorderLayout(0, 20));
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(card, BorderLayout.CENTER);
    add(body, BorderLayout.CENTER);
  }

  private void loadMeters() {
    meterCombo.removeAllItems();
    try {
      DatabaseConnection db = new DatabaseConnection();
      ResultSet rs = db.statement.executeQuery("SELECT meter_number FROM emp ORDER BY meter_number");
      while (rs.next()) meterCombo.addItem(rs.getString("meter_number"));
      db.close();
    } catch (Exception ignored) {}
  }

  private void loadHistory() {
    model.setRowCount(0);
    if (meterCombo.getSelectedItem() == null) return;

    try {
      DatabaseConnection db = new DatabaseConnection();
      String meter = (String) meterCombo.getSelectedItem();
      ResultSet rs = db.statement.executeQuery("SELECT * FROM bill WHERE meter_number=" + meter);
      while (rs.next()) {
        model.addRow(new Object[]{
            rs.getString("month"),
            rs.getString("units"),
            rs.getString("amount")
        });
      }
      db.close();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
