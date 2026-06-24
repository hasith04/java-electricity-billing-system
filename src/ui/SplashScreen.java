package ui;

import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SplashScreen extends JFrame {
  public SplashScreen() {
    super("PowerGrid — Electricity Billing");
    setUndecorated(true);
    setSize(520, 360);
    setLocationRelativeTo(null);

    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(Theme.SIDEBAR);
    root.setBorder(new EmptyBorder(40, 48, 40, 48));

    JLabel logo = new JLabel("⚡ PowerGrid");
    logo.setFont(new Font("Segoe UI", Font.BOLD, 36));
    logo.setForeground(Color.WHITE);
    logo.setHorizontalAlignment(SwingConstants.CENTER);

    JLabel tagline = new JLabel("Modern Electricity Billing System");
    tagline.setFont(Theme.FONT_BODY);
    tagline.setForeground(Theme.TEXT_ON_DARK);
    tagline.setHorizontalAlignment(SwingConstants.CENTER);

    JProgressBar progress = new JProgressBar();
    progress.setIndeterminate(true);
    progress.setForeground(Theme.PRIMARY);
    progress.setBackground(Theme.SIDEBAR_HOVER);
    progress.setBorderPainted(false);

    JPanel center = new JPanel(new GridLayout(2, 1, 0, 8));
    center.setOpaque(false);
    center.add(logo);
    center.add(tagline);

    root.add(center, BorderLayout.CENTER);
    root.add(progress, BorderLayout.SOUTH);
    setContentPane(root);

    new Thread(() -> {
      try {
        Thread.sleep(2500);
        SwingUtilities.invokeLater(() -> {
          setVisible(false);
          dispose();
          new LoginFrame().setVisible(true);
        });
      } catch (InterruptedException ignored) {
      }
    }).start();
  }
}
