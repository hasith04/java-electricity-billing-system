package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

public class NewCustomerPanel extends JPanel {
  private final Runnable onSuccess;
  private final JTextField nameField = UIComponents.textField();
  private final JTextField meterField = UIComponents.textField();
  private final JTextField addressField = UIComponents.textField();
  private final JTextField stateField = UIComponents.textField();
  private final JTextField cityField = UIComponents.textField();
  private final JTextField emailField = UIComponents.textField();
  private final JTextField phoneField = UIComponents.textField();

  public NewCustomerPanel(Runnable onSuccess) {
    this.onSuccess = onSuccess;
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(UIComponents.title("New Customer"));
    header.add(Box.createVerticalStrut(4));
    header.add(UIComponents.subtitle("Register a new electricity consumer"));

    JPanel card = UIComponents.card();
    card.setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 8, 8, 8);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    addField(card, gbc, 0, "Full Name", nameField);
    addField(card, gbc, 1, "Meter Number", meterField);
    addField(card, gbc, 2, "Address", addressField);
    addField(card, gbc, 3, "State", stateField);
    addField(card, gbc, 4, "City", cityField);
    addField(card, gbc, 5, "Email", emailField);
    addField(card, gbc, 6, "Phone Number", phoneField);

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
    actions.setOpaque(false);
    JButton clearBtn = UIComponents.secondaryButton("Clear");
    JButton submitBtn = UIComponents.primaryButton("Add Customer");
    clearBtn.addActionListener(e -> clearForm());
    submitBtn.addActionListener(e -> submit());
    actions.add(clearBtn);
    actions.add(submitBtn);

    gbc.gridx = 0;
    gbc.gridy = 7;
    gbc.gridwidth = 2;
    gbc.insets = new Insets(20, 8, 0, 8);
    card.add(actions, gbc);

    JPanel center = new JPanel(new BorderLayout(0, 20));
    center.setOpaque(false);
    center.add(header, BorderLayout.NORTH);
    center.add(card, BorderLayout.CENTER);
    add(center, BorderLayout.CENTER);
  }

  private void addField(JPanel card, GridBagConstraints gbc, int row, String label, JComponent field) {
    gbc.gridx = 0;
    gbc.gridy = row;
    gbc.gridwidth = 1;
    gbc.weightx = 0.3;
    card.add(UIComponents.fieldLabel(label), gbc);

    gbc.gridx = 1;
    gbc.weightx = 0.7;
    field.setPreferredSize(new Dimension(0, 42));
    card.add(field, gbc);
  }

  private void clearForm() {
    nameField.setText("");
    meterField.setText("");
    addressField.setText("");
    stateField.setText("");
    cityField.setText("");
    emailField.setText("");
    phoneField.setText("");
  }

  private void submit() {
    String name = nameField.getText().trim();
    String meter = meterField.getText().trim();
    if (name.isEmpty() || meter.isEmpty()) {
      JOptionPane.showMessageDialog(this, "Name and meter number are required.", "Validation", JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      DatabaseConnection db = new DatabaseConnection();
      String q = "INSERT INTO emp VALUES('" + name + "','" + meter + "','" + addressField.getText().trim()
          + "','" + stateField.getText().trim() + "','" + cityField.getText().trim() + "','"
          + emailField.getText().trim() + "','" + phoneField.getText().trim() + "')";
      db.statement.executeUpdate(q);
      db.close();
      JOptionPane.showMessageDialog(this, "Customer added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
      clearForm();
      if (onSuccess != null) onSuccess.run();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
