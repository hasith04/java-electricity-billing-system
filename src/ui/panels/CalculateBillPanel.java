package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

public class CalculateBillPanel extends JPanel {
  private final JComboBox<String> meterCombo = new JComboBox<>();
  private final JComboBox<String> monthCombo = new JComboBox<>();
  private final JTextField unitsField = UIComponents.textField();
  private final JLabel totalLabel = new JLabel("₹ 0");

  public CalculateBillPanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(UIComponents.title("Calculate Bill"));
    header.add(Box.createVerticalStrut(4));
    header.add(UIComponents.subtitle("Compute charges based on units consumed"));

    JPanel card = UIComponents.card();
    card.setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    styleCombo(meterCombo);
    styleCombo(monthCombo);
    loadMonths();
    loadMeters();

    addRow(card, gbc, 0, "Meter Number", meterCombo);
    addRow(card, gbc, 1, "Billing Month", monthCombo);
    addRow(card, gbc, 2, "Units Consumed", unitsField);

    unitsField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
      public void insertUpdate(javax.swing.event.DocumentEvent e) { updatePreview(); }
      public void removeUpdate(javax.swing.event.DocumentEvent e) { updatePreview(); }
      public void changedUpdate(javax.swing.event.DocumentEvent e) { updatePreview(); }
    });

    JPanel preview = new JPanel(new BorderLayout());
    preview.setOpaque(false);
    preview.setBorder(new EmptyBorder(8, 10, 0, 10));
    JLabel previewTitle = UIComponents.fieldLabel("Estimated Total");
    previewTitle.setFont(Theme.FONT_SUBHEADING);
    totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
    totalLabel.setForeground(Theme.PRIMARY);
    preview.add(previewTitle, BorderLayout.NORTH);
    preview.add(totalLabel, BorderLayout.CENTER);

    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    card.add(preview, gbc);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
    actions.setOpaque(false);
    JButton submitBtn = UIComponents.primaryButton("Save Bill");
    submitBtn.addActionListener(e -> saveBill());
    actions.add(submitBtn);

    gbc.gridy = 4;
    gbc.insets = new Insets(16, 10, 0, 10);
    card.add(actions, gbc);

    JPanel body = new JPanel(new BorderLayout(0, 20));
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(card, BorderLayout.CENTER);
    add(body, BorderLayout.CENTER);
  }

  private void styleCombo(JComboBox<String> combo) {
    combo.setFont(Theme.FONT_BODY);
    combo.setPreferredSize(new Dimension(0, 42));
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
    if (meterCombo.getItemCount() == 0) meterCombo.addItem("No customers yet");
  }

  private void addRow(JPanel card, GridBagConstraints gbc, int row, String label, JComponent field) {
    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.gridwidth = 1;
    gbc.weightx = 0.35;
    card.add(UIComponents.fieldLabel(label), gbc);
    gbc.gridx = 1;
    gbc.weightx = 0.65;
    card.add(field, gbc);
  }

  private int calculateAmount(int units) {
    return units * 7 + 50 + 12 + 102 + 20 + 50;
  }

  private void updatePreview() {
    try {
      int units = Integer.parseInt(unitsField.getText().trim());
      totalLabel.setText("₹ " + calculateAmount(units));
    } catch (NumberFormatException e) {
      totalLabel.setText("₹ 0");
    }
  }

  private void saveBill() {
    if (meterCombo.getSelectedItem() == null || "No customers yet".equals(meterCombo.getSelectedItem())) {
      JOptionPane.showMessageDialog(this, "Add a customer first.", "Validation", JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      int units = Integer.parseInt(unitsField.getText().trim());
      if (units < 0) throw new NumberFormatException();

      String meter = (String) meterCombo.getSelectedItem();
      String month = (String) monthCombo.getSelectedItem();
      int amount = calculateAmount(units);

      DatabaseConnection db = new DatabaseConnection();
      String q = "INSERT INTO bill VALUES('" + meter + "','" + month + "','" + units + "','" + amount + "')";
      db.statement.executeUpdate(q);
      db.close();

      JOptionPane.showMessageDialog(this, "Bill saved. Total: ₹" + amount, "Success", JOptionPane.INFORMATION_MESSAGE);
      unitsField.setText("");
      updatePreview();
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(this, "Enter a valid number of units.", "Validation", JOptionPane.WARNING_MESSAGE);
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
