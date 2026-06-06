package view;

import controller.LoginController;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField loginField;
    private JPasswordField passwordField;
    private LoginController controller;

    public LoginFrame() {
        setTitle("Club Sportif - Connexion");
        setSize(420, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        controller = new LoginController(this);

        // ── Outer wrapper (centres the card) ──────────────────────────────
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(UITheme.BG_DARK);
        outer.setBorder(new EmptyBorder(30, 40, 30, 40));

        // ── Card (GridBagLayout so every row stretches to full width) ─────
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(UITheme.BG_SURFACE);
        card.setBorder(new EmptyBorder(36, 36, 36, 36));

        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx     = 0;
        gc.fill      = GridBagConstraints.HORIZONTAL;
        gc.weightx   = 1.0;   // ← makes every row fill the card width
        gc.anchor    = GridBagConstraints.WEST;
        gc.insets    = new Insets(0, 0, 0, 0);

        int row = 0;

        // Icon
        gc.gridy = row++; gc.insets = new Insets(0, 0, 6, 0);
        JLabel icon = new JLabel("", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 44));
        card.add(icon, gc);

        // Title
        gc.gridy = row++; gc.insets = new Insets(0, 0, 2, 0);
        JLabel title = new JLabel("Club Sportif", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.TEXT_PRIMARY);
        card.add(title, gc);

        // Subtitle
        gc.gridy = row++; gc.insets = new Insets(0, 0, 16, 0);
        JLabel subtitle = new JLabel("Espace de connexion", SwingConstants.CENTER);
        subtitle.setFont(UITheme.FONT_SMALL);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);
        card.add(subtitle, gc);

        // Accent divider
        gc.gridy = row++; gc.insets = new Insets(0, 0, 24, 0);
        JSeparator sep = new JSeparator();
        sep.setForeground(UITheme.ACCENT);
        sep.setBackground(UITheme.ACCENT);
        sep.setPreferredSize(new Dimension(1, 2));
        card.add(sep, gc);

        // Login label
        gc.gridy = row++; gc.insets = new Insets(0, 0, 6, 0);
        card.add(UITheme.formLabel("Login"), gc);

        // Login field
        gc.gridy = row++; gc.insets = new Insets(0, 0, 16, 0);
        loginField = UITheme.textField("");
        loginField.setPreferredSize(new Dimension(0, 38));  // height hint; width from gc.weightx
        card.add(loginField, gc);

        // Password label
        gc.gridy = row++; gc.insets = new Insets(0, 0, 6, 0);
        card.add(UITheme.formLabel("Mot de passe"), gc);

        // Password field
        gc.gridy = row++; gc.insets = new Insets(0, 0, 28, 0);
        passwordField = UITheme.passwordField();
        passwordField.setPreferredSize(new Dimension(0, 38));
        card.add(passwordField, gc);

        // Login button
        gc.gridy = row++; gc.insets = new Insets(0, 0, 0, 0);
        JButton loginBtn = UITheme.primaryButton("Se connecter");
        loginBtn.setPreferredSize(new Dimension(0, 42));
        loginBtn.addActionListener(e -> {
            String login    = loginField.getText();
            String password = new String(passwordField.getPassword());
            controller.login(login, password);
        });
        card.add(loginBtn, gc);

        getRootPane().setDefaultButton(loginBtn);

        outer.add(card);
        setContentPane(outer);
        setVisible(true);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur de connexion", JOptionPane.ERROR_MESSAGE);
    }
}