package ui.panels;

import theme.Theme;
import theme.UIComponents;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URI;

public class PayBillPanel extends JPanel {
  public PayBillPanel() {
    setLayout(new BorderLayout());
    setBackground(Theme.BACKGROUND);
    setBorder(new EmptyBorder(32, 36, 32, 36));

    JPanel header = new JPanel();
    header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
    header.setOpaque(false);
    header.add(UIComponents.title("Pay Bill"));
    header.add(Box.createVerticalStrut(4));
    header.add(UIComponents.subtitle("Process electricity bill payments online"));

    JPanel card = UIComponents.card();
    card.setLayout(new BorderLayout(0, 20));

    JLabel info = new JLabel("<html><div style='width:500px'>You will be redirected to a secure payment portal to complete your electricity bill payment.</div></html>");
    info.setFont(Theme.FONT_BODY);
    info.setForeground(Theme.TEXT_SECONDARY);

    JEditorPane browser = new JEditorPane();
    browser.setEditable(false);
    try {
      browser.setPage("https://paytm.com/electricity-bill-payment");
    } catch (Exception e) {
      browser.setContentType("text/html");
      browser.setText("<html><body style='font-family:Segoe UI;color:#64748B;padding:24px'>Could not load payment page. Use the button below to open in your browser.</body></html>");
    }

    JScrollPane scroll = new JScrollPane(browser);
    scroll.setPreferredSize(new Dimension(0, 420));
    scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));

    JButton openBtn = UIComponents.primaryButton("Open in Browser");
    openBtn.addActionListener(e -> {
      try {
        Desktop.getDesktop().browse(new URI("https://paytm.com/electricity-bill-payment"));
      } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Could not open browser.", "Error", JOptionPane.ERROR_MESSAGE);
      }
    });

    JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    actions.setOpaque(false);
    actions.add(openBtn);

    card.add(info, BorderLayout.NORTH);
    card.add(scroll, BorderLayout.CENTER);
    card.add(actions, BorderLayout.SOUTH);

    JPanel body = new JPanel(new BorderLayout(0, 20));
    body.setOpaque(false);
    body.add(header, BorderLayout.NORTH);
    body.add(card, BorderLayout.CENTER);
    add(body, BorderLayout.CENTER);
  }
}
