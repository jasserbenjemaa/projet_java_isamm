package view;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChangePasswordDialog extends JDialog {
    private JPasswordField newPwdField, confirmField;
    private Member member;
    private MemberFrame parentFrame;

    public ChangePasswordDialog(MemberFrame parent, Member member) {
        super(parent, "Changement de mot de passe", true);
        this.parentFrame = parent;
        this.member      = member;

        setSize(420, 220);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_SURFACE);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(UITheme.BG_SURFACE);
        content.setBorder(new EmptyBorder(20, 24, 16, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 4, 6, 4);

        // Title
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.weightx = 1;
        JLabel title = new JLabel("Nouveau mot de passe");
        title.setFont(UITheme.FONT_HEADING);
        title.setForeground(UITheme.ACCENT2);
        content.add(title, gc);

        gc.gridwidth = 1;

        // New password
        gc.gridx = 0; gc.gridy = 1; gc.weightx = 0.4;
        content.add(UITheme.formLabel("Nouveau mdp :"), gc);
        gc.gridx = 1; gc.weightx = 0.6;
        newPwdField = UITheme.passwordField();
        content.add(newPwdField, gc);

        // Confirm
        gc.gridx = 0; gc.gridy = 2; gc.weightx = 0.4;
        content.add(UITheme.formLabel("Confirmation :"), gc);
        gc.gridx = 1; gc.weightx = 0.6;
        confirmField = UITheme.passwordField();
        content.add(confirmField, gc);

        // Buttons
        gc.gridx = 0; gc.gridy = 3; gc.gridwidth = 2;
        gc.insets = new Insets(16, 4, 4, 4);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(UITheme.BG_SURFACE);
        JButton cancelBtn = UITheme.secondaryButton("Annuler");
        JButton saveBtn   = UITheme.primaryButton("Changer");
        cancelBtn.addActionListener(e -> dispose());
        saveBtn.addActionListener(e -> change());
        btnRow.add(cancelBtn);
        btnRow.add(saveBtn);
        content.add(btnRow, gc);

        setContentPane(content);
        setVisible(true);
    }

    private void change() {
        String newPwd  = new String(newPwdField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if (newPwd.isEmpty() || !newPwd.equals(confirm)) {
            JOptionPane.showMessageDialog(this,
                    "Les mots de passe ne correspondent pas ou sont vides.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        member.setPassword(newPwd);
        member.setFirstLogin(false);
        DataStore.getInstance().updateMember(member);
        JOptionPane.showMessageDialog(this, "Mot de passe modifié avec succès !");
        dispose();
        if (parentFrame != null) parentFrame.dispose();
        new MemberFrame(member);
    }
}