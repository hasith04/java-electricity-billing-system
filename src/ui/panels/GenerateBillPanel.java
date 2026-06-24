package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

public class GenerateBillPanel extends JPanel {
  private final JComboBox<String> meterCombo = new JComboBox<>();
  private final JComboBox<String> monthCombo = new JComboBox<>();
  private final JTextArea billArea = new JTextArea();

  public GenerateBillPanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(UIComponents.title("Generate Bill"));
    header.add(Box.createVerticalStrut(4));
    header.add(UIComponents.subtitle("Create a printable electricity invoice"));

    JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
    controls.setOpaque(false);
    controls.setBorder(new EmptyBorder(0, 0, 16, 0));

    meterCombo.setPreferredSize(new Dimension(160, 40));
    monthCombo.setPreferredSize(new Dimension(160, 40));
    loadMonths();
    loadMeters();

    controls.add(UIComponents.fieldLabel("Meter:"));
    controls.add(meterCombo);
    controls.add(Box.createHorizontalStrut(12));
    controls.add(UIComponents.fieldLabel("Month:"));
    controls.add(monthCombo);

    JButton generateBtn = UIComponents.primaryButton("Generate");
    generateBtn.addActionListener(e -> generate());
    controls.add(Box.createHorizontalStrut(12));
    controls.add(generateBtn);

    billArea.setFont(new Font("Consolas", Font.PLAIN, 14));
    billArea.setEditable(false);
    billArea.setBackground(Theme.SURFACE);
    billArea.setBorder(new EmptyBorder(16, 20, 16, 20));
    billArea.setText("Select a meter and month, then click Generate.");

    JScrollPane scroll = new JScrollPane(billArea);
    scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));

    JPanel card = UIComponents.card();
    card.setLayout(new BorderLayout());
    card.add(controls, BorderLayout.NORTH);
    card.add(scroll, BorderLayout.CENTER);

    JPanel body = new JPanel(new BorderLayout(0, 20));
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(card, BorderLayout.CENTER);
    add(body, BorderLayout.CENTER);
  }

  private void loadMonths() {
    String[] months = {"January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"};
    for (String m : months) monthCombo.addItem(m);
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

  private void generate() {
    if (meterCombo.getSelectedItem() == null) {
      JOptionPane.showMessageDialog(this, "No meter selected.", "Validation", JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      DatabaseConnection db = new DatabaseConnection();
      String meter = (String) meterCombo.getSelectedItem();
      String month = (String) monthCombo.getSelectedItem();

      StringBuilder bill = new StringBuilder();
      bill.append("══════════════════════════════════════════\n");
      bill.append("         POWERGRID ELECTRICITY LIMITED\n");
      bill.append("   ELECTRICITY BILL FOR ").append(month.toUpperCase()).append(" 2026\n");
      bill.append("══════════════════════════════════════════\n\n");

      ResultSet rs = db.statement.executeQuery("SELECT * FROM emp WHERE meter_number=" + meter);
      if (rs.next()) {
        bill.append("Customer Name : ").append(rs.getString("name")).append("\n");
        bill.append("Meter Number  : ").append(rs.getString("meter_number")).append("\n");
        bill.append("Address       : ").append(rs.getString("address")).append("\n");
        bill.append("State         : ").append(rs.getString("state")).append("\n");
        bill.append("City          : ").append(rs.getString("city")).append("\n");
        bill.append("Email         : ").append(rs.getString("email")).append("\n");
        bill.append("Phone         : ").append(rs.getString("phone")).append("\n");
        bill.append("──────────────────────────────────────────\n\n");
      }

      rs = db.statement.executeQuery("SELECT * FROM tax");
      if (rs.next()) {
        bill.append("Meter Location: ").append(rs.getString("meter_location")).append("\n");
        bill.append("Meter Type    : ").append(rs.getString("meter_type")).append("\n");
        bill.append("Phase Code    : ").append(rs.getString("phase_code")).append("\n");
        bill.append("Bill Type     : ").append(rs.getString("bill_type")).append("\n");
        bill.append("Days          : ").append(rs.getString("days")).append("\n\n");
        bill.append("Meter Rent    : ₹").append(rs.getString("meter_rent")).append("\n");
        bill.append("MCB Rent      : ₹").append(rs.getString("mcb_rent")).append("\n");
        bill.append("Service Tax   : ₹").append(rs.getString("service_rent")).append("\n");
        bill.append("GST @ 9%      : ₹").append(rs.getString("gst")).append("\n\n");
      }

      rs = db.statement.executeQuery("SELECT * FROM bill WHERE meter_number=" + meter);
      if (rs.next()) {
        bill.append("──────────────────────────────────────────\n");
        bill.append("Current Month : ").append(rs.getString("month")).append("\n");
        bill.append("Units Consumed: ").append(rs.getString("units")).append("\n");
        bill.append("Total Charges : ₹").append(rs.getString("amount")).append("\n");
        bill.append("══════════════════════════════════════════\n");
        bill.append("TOTAL PAYABLE : ₹").append(rs.getString("amount")).append("\n");
        bill.append("══════════════════════════════════════════\n");
      } else {
        bill.append("\nNo bill record found for this meter.\n");
      }

      billArea.setText(bill.toString());
      db.close();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
