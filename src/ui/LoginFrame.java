package ui;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {
  private final JTextField usernameField;
  private final JPasswordField passwordField;

  public LoginFrame() {
    super("Sign In — PowerGrid");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(900, 560);
    setLocationRelativeTo(null);
    setMinimumSize(new Dimension(800, 520));

    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(Theme.BACKGROUND);

    JPanel brandPanel = new JPanel();
    brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));
    brandPanel.setBackground(Theme.PRIMARY);
    brandPanel.setBorder(new EmptyBorder(60, 48, 60, 48));

    JLabel brandIcon = new JLabel("⚡");
    brandIcon.setFont(new Font("Segoe UI", Font.PLAIN, 64));
    brandIcon.setForeground(Color.WHITE);
    brandIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel brandTitle = new JLabel("PowerGrid");
    brandTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
    brandTitle.setForeground(Color.WHITE);
    brandTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel brandDesc = new JLabel("<html><div style='width:280px'>Secure access to customer records, billing, and payment management.</div></html>");
    brandDesc.setFont(Theme.FONT_BODY);
    brandDesc.setForeground(new Color(219, 234, 254));
    brandDesc.setAlignmentX(Component.LEFT_ALIGNMENT);
    brandDesc.setBorder(new EmptyBorder(16, 0, 0, 0));

    brandPanel.add(brandIcon);
    brandPanel.add(Box.createVerticalStrut(12));
    brandPanel.add(brandTitle);
    brandPanel.add(brandDesc);

    JPanel formWrapper = new JPanel(new GridBagLayout());
    formWrapper.setBackground(Theme.BACKGROUND);
    formWrapper.setBorder(new EmptyBorder(40, 56, 40, 56));

    JPanel formCard = UIComponents.card();
    formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
    formCard.setPreferredSize(new Dimension(380, 0));

    JLabel heading = UIComponents.title("Welcome back");
    JLabel sub = UIComponents.subtitle("Sign in to your account to continue");

    usernameField = UIComponents.textField();
    usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    passwordField = UIComponents.passwordField();
    passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

  JButton loginBtn = UIComponents.primaryButton("Sign In");
    loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
    loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
    loginBtn.addActionListener(this::handleLogin);
    passwordField.addActionListener(this::handleLogin);

    formCard.add(heading);
    formCard.add(Box.createVerticalStrut(6));
    formCard.add(sub);
    formCard.add(Box.createVerticalStrut(28));
    formCard.add(UIComponents.fieldLabel("Username"));
    formCard.add(Box.createVerticalStrut(8));
    formCard.add(usernameField);
    formCard.add(Box.createVerticalStrut(18));
    formCard.add(UIComponents.fieldLabel("Password"));
    formCard.add(Box.createVerticalStrut(8));
    formCard.add(passwordField);
    formCard.add(Box.createVerticalStrut(28));
    formCard.add(loginBtn);

    formWrapper.add(formCard);

    root.add(brandPanel, BorderLayout.WEST);
    root.add(formWrapper, BorderLayout.CENTER);
    setContentPane(root);
  }

  private void handleLogin(ActionEvent e) {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());

    if (username.isEmpty() || password.isEmpty()) {
      JOptionPane.showMessageDialog(this, "Please enter username and password.", "Validation", JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      DatabaseConnection db = new DatabaseConnection();
      if (db.statement == null) {
        JOptionPane.showMessageDialog(this, "Could not connect to database. Check MySQL is running.", "Connection Error", JOptionPane.ERROR_MESSAGE);
        return;
      }

      String query = "SELECT * FROM login WHERE username = '" + username + "' AND password = '" + password + "'";
      ResultSet rs = db.statement.executeQuery(query);

      if (rs.next()) {
        setVisible(false);
        dispose();
        new MainFrame(username).setVisible(true);
      } else {
        JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
      }
      db.close();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Login error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }
}
