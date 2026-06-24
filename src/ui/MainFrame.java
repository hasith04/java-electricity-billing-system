package ui;

import theme.Theme;
import theme.UIComponents;
import ui.panels.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {
  private final CardLayout cardLayout = new CardLayout();
  private final JPanel contentPanel = new JPanel(cardLayout);
  private final Map<String, JButton> navButtons = new LinkedHashMap<>();
  private final String username;
  private HomePanel homePanel;

  public MainFrame(String username) {
    super("PowerGrid — Dashboard");
    this.username = username;
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1280, 800);
    setLocationRelativeTo(null);
    setMinimumSize(new Dimension(1024, 680));

    JPanel root = new JPanel(new BorderLayout());
    root.setBackground(Theme.BACKGROUND);
    root.add(buildSidebar(), BorderLayout.WEST);
    root.add(buildMainArea(), BorderLayout.CENTER);
    setContentPane(root);

    showPanel("home");
  }

  private JPanel buildSidebar() {
    JPanel sidebar = new JPanel(new BorderLayout());
    sidebar.setBackground(Theme.SIDEBAR);
    sidebar.setPreferredSize(new Dimension(260, 0));

    JPanel brand = new JPanel(new BorderLayout());
    brand.setBackground(Theme.SIDEBAR);
    brand.setBorder(new EmptyBorder(28, 24, 24, 24));

    JLabel logo = new JLabel("⚡ PowerGrid");
    logo.setFont(Theme.FONT_LOGO);
    logo.setForeground(Color.WHITE);

    JLabel user = new JLabel("Signed in as " + username);
    user.setFont(Theme.FONT_SMALL);
    user.setForeground(Theme.TEXT_ON_DARK);
    user.setBorder(new EmptyBorder(6, 0, 0, 0));

    brand.add(logo, BorderLayout.NORTH);
    brand.add(user, BorderLayout.SOUTH);

    JPanel nav = new JPanel();
    nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
    nav.setBackground(Theme.SIDEBAR);
    nav.setBorder(new EmptyBorder(8, 12, 8, 12));

    addNavButton(nav, "home", "Dashboard");
    addNavButton(nav, "newCustomer", "New Customer");
    addNavButton(nav, "customers", "Customer Details");
    addNavButton(nav, "calculate", "Calculate Bill");
    addNavButton(nav, "generate", "Generate Bill");
    addNavButton(nav, "lastBill", "Last Bill");
    addNavButton(nav, "pay", "Pay Bill");

    JButton logout = UIComponents.sidebarButton("Sign Out", false);
    logout.setForeground(Theme.DANGER);
    logout.addActionListener(e -> {
      dispose();
      new LoginFrame().setVisible(true);
    });

    JPanel bottom = new JPanel(new BorderLayout());
    bottom.setBackground(Theme.SIDEBAR);
    bottom.setBorder(new EmptyBorder(12, 12, 20, 12));
    bottom.add(logout, BorderLayout.SOUTH);

    sidebar.add(brand, BorderLayout.NORTH);
    sidebar.add(nav, BorderLayout.CENTER);
    sidebar.add(bottom, BorderLayout.SOUTH);
    return sidebar;
  }

  private void addNavButton(JPanel nav, String key, String label) {
    JButton button = UIComponents.sidebarButton(label, "home".equals(key));
    button.setAlignmentX(Component.LEFT_ALIGNMENT);
    button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
    button.addActionListener(e -> showPanel(key));
    nav.add(button);
    nav.add(Box.createVerticalStrut(4));
    navButtons.put(key, button);
  }

  private JPanel buildMainArea() {
    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(Theme.BACKGROUND);
    main.setBorder(new EmptyBorder(0, 0, 0, 0));

    contentPanel.setBackground(Theme.BACKGROUND);
    homePanel = new HomePanel();
    contentPanel.add(homePanel, "home");
    contentPanel.add(new NewCustomerPanel(this::refreshHome), "newCustomer");
    contentPanel.add(new CustomerDetailsPanel(), "customers");
    contentPanel.add(new CalculateBillPanel(), "calculate");
    contentPanel.add(new GenerateBillPanel(), "generate");
    contentPanel.add(new LastBillPanel(), "lastBill");
    contentPanel.add(new PayBillPanel(), "pay");

    main.add(contentPanel, BorderLayout.CENTER);
    return main;
  }

  private void showPanel(String key) {
    navButtons.forEach((k, btn) -> {
      boolean active = k.equals(key);
      btn.setBackground(active ? Theme.SIDEBAR_ACTIVE : Theme.SIDEBAR);
      btn.setForeground(active ? Color.WHITE : Theme.TEXT_ON_DARK);
    });
    cardLayout.show(contentPanel, key);
  }

  private void refreshHome() {
    contentPanel.remove(homePanel);
    homePanel = new HomePanel();
    contentPanel.add(homePanel, "home");
    showPanel("home");
    contentPanel.revalidate();
    contentPanel.repaint();
  }
}
