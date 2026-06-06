package view;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AddEditMemberDialog extends JDialog {
    private JTextField loginField, pwdField, firstNameField, lastNameField,
                       birthField, addressField, phoneField, emailField, weightField;
    private Member member;
    private boolean isAdd;
    private AdminFrame parent;

    public AddEditMemberDialog(AdminFrame parent, Member member, boolean isAdd) {
        super(parent, isAdd ? "Ajouter un membre" : "Modifier un membre", true);
        this.parent = parent;
        this.member = member;
        this.isAdd  = isAdd;

        setSize(480, 560);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_SURFACE);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(UITheme.BG_SURFACE);
        content.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(5, 4, 5, 4);
        gc.anchor = GridBagConstraints.WEST;

        // Title
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.weightx = 1;
        JLabel title = new JLabel(isAdd ? "Nouveau membre" : "Modifier membre");
        title.setFont(UITheme.FONT_HEADING);
        title.setForeground(UITheme.ACCENT);
        content.add(title, gc);

        gc.gridwidth = 1;

        String g = isAdd ? "" : member.getLogin();
        loginField     = addRow(content, gc, 1, "Login :",                  g);
        pwdField       = addRow(content, gc, 2, "Mot de passe :",            isAdd ? "" : member.getPassword());
        firstNameField = addRow(content, gc, 3, "Nom :",                     isAdd ? "" : member.getFirstName());
        lastNameField  = addRow(content, gc, 4, "Prénom :",                  isAdd ? "" : member.getLastName());
        birthField     = addRow(content, gc, 5, "Date naissance (yyyy-mm-dd):", isAdd ? "" : member.getBirthDate().toString());
        addressField   = addRow(content, gc, 6, "Adresse :",                 isAdd ? "" : member.getAddress());
        phoneField     = addRow(content, gc, 7, "Téléphone :",               isAdd ? "" : member.getPhone());
        emailField     = addRow(content, gc, 8, "Email :",                   isAdd ? "" : member.getEmail());
        weightField    = addRow(content, gc, 9, "Poids (kg) :",              isAdd ? "" : String.valueOf(member.getWeight()));

        // Buttons
        gc.gridx = 0; gc.gridy = 10; gc.gridwidth = 2;
        gc.insets = new Insets(16, 4, 4, 4);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(UITheme.BG_SURFACE);
        JButton cancelBtn = UITheme.secondaryButton("Annuler");
        JButton saveBtn   = UITheme.primaryButton("Enregistrer");
        cancelBtn.addActionListener(e -> dispose());
        saveBtn.addActionListener(e -> save());
        btnRow.add(cancelBtn);
        btnRow.add(saveBtn);
        content.add(btnRow, gc);

        setContentPane(content);
        setVisible(true);
    }

    private JTextField addRow(JPanel panel, GridBagConstraints gc,
                               int row, String label, String value) {
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0.35;
        panel.add(UITheme.formLabel(label), gc);
        gc.gridx = 1; gc.weightx = 0.65;
        JTextField field = UITheme.textField(value);
        panel.add(field, gc);
        return field;
    }

    private void save() {
        try {
            String login     = loginField.getText().trim();
            String pwd       = pwdField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName  = lastNameField.getText().trim();
            LocalDate birth  = LocalDate.parse(birthField.getText().trim(),
                                               DateTimeFormatter.ISO_LOCAL_DATE);
            String address   = addressField.getText().trim();
            String phone     = phoneField.getText().trim();
            String email     = emailField.getText().trim();
            double weight    = Double.parseDouble(weightField.getText().trim());

            if (login.isEmpty() || pwd.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Login, mot de passe, nom et prénom sont obligatoires.",
                        "Champs manquants", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (isAdd) {
                parent.controller.addMember(
                        new Member(0, login, pwd, firstName, lastName, birth, address, phone, email, weight));
            } else {
                member.setLogin(login);
                member.setPassword(pwd);
                member.setFirstName(firstName);
                member.setLastName(lastName);
                member.setBirthDate(birth);
                member.setAddress(address);
                member.setPhone(phone);
                member.setEmail(email);
                member.setWeight(weight);
                parent.controller.updateMember(member);
            }
            dispose();
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Format de date invalide – utilisez yyyy-mm-dd.",
                    "Erreur de format", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Le poids doit être un nombre (ex : 72.5).",
                    "Erreur de format", JOptionPane.ERROR_MESSAGE);
        }
    }
}