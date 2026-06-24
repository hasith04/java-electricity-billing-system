package ui.panels;

import db.DatabaseConnection;
import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.ResultSet;

public class HomePanel extends JPanel {
  public HomePanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel(new BorderLayout());
    header.setOpaque(false);

    JLabel title = UIComponents.title("Dashboard");
    JLabel subtitle = UIComponents.subtitle("Overview of your electricity billing operations");

    JPanel titleBox = new JPanel();
    titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
    titleBox.setOpaque(false);
    titleBox.add(title);
    titleBox.add(Box.createVerticalStrut(4));
    titleBox.add(subtitle);
    header.add(titleBox, BorderLayout.WEST);

    JPanel stats = new JPanel(new GridLayout(1, 3, 20, 0));
    stats.setOpaque(false);
    stats.setBorder(new EmptyBorder(28, 0, 0, 0));

    int customers = 0;
    int bills = 0;
    int revenue = 0;

    try {
      DatabaseConnection db = new DatabaseConnection();
      ResultSet rs = db.statement.executeQuery("SELECT COUNT(*) AS c FROM emp");
      if (rs.next()) customers = rs.getInt("c");

      rs = db.statement.executeQuery("SELECT COUNT(*) AS c FROM bill");
      if (rs.next()) bills = rs.getInt("c");

      rs = db.statement.executeQuery("SELECT COALESCE(SUM(CAST(amount AS UNSIGNED)), 0) AS total FROM bill");
      if (rs.next()) revenue = rs.getInt("total");
      db.close();
    } catch (Exception ignored) {}

    stats.add(UIComponents.statCard("Total Customers", String.valueOf(customers), Theme.PRIMARY));
    stats.add(UIComponents.statCard("Bills Generated", String.valueOf(bills), Theme.SUCCESS));
    stats.add(UIComponents.statCard("Total Revenue (₹)", String.valueOf(revenue), Theme.WARNING));

    JPanel body = new JPanel(new BorderLayout());
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(stats, BorderLayout.CENTER);

    JPanel quickCard = UIComponents.card();
    quickCard.setLayout(new BoxLayout(quickCard, BoxLayout.Y_AXIS));
    quickCard.setBorder(new EmptyBorder(24, 28, 24, 28));

    JLabel quickTitle = UIComponents.fieldLabel("Quick Actions");
    quickTitle.setFont(Theme.FONT_SUBHEADING);
    quickCard.add(quickTitle);
    quickCard.add(Box.createVerticalStrut(12));
    quickCard.add(UIComponents.subtitle("Use the sidebar to add customers, calculate bills, generate invoices, and process payments."));

    body.add(quickCard, BorderLayout.SOUTH);
    add(body, BorderLayout.CENTER);
  }
}
