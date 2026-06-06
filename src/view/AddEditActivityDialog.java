package view;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddEditActivityDialog extends JDialog {
    private JTextField nameField, descField, capacityField, scheduleField;
    private Activity activity;
    private boolean isAdd;
    private AdminFrame parent;

    public AddEditActivityDialog(AdminFrame parent, Activity activity, boolean isAdd) {
        super(parent, isAdd ? "Ajouter une activité" : "Modifier une activité", true);
        this.parent   = parent;
        this.activity = activity;
        this.isAdd    = isAdd;

        setSize(460, 340);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_SURFACE);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(UITheme.BG_SURFACE);
        content.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill   = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 4, 6, 4);
        gc.anchor = GridBagConstraints.WEST;

        // Title
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.weightx = 1;
        JLabel title = new JLabel(isAdd ? "Nouvelle activite" : "Modifier activite");
        title.setFont(UITheme.FONT_HEADING);
        title.setForeground(UITheme.ACCENT2);
        content.add(title, gc);

        gc.gridwidth = 1;
        nameField     = addRow(content, gc, 1, "Nom :",           isAdd ? "" : activity.getName());
        descField     = addRow(content, gc, 2, "Description :",   isAdd ? "" : activity.getDescription());
        capacityField = addRow(content, gc, 3, "Capacité max :",  isAdd ? "" : String.valueOf(activity.getMaxCapacity()));
        scheduleField = addRow(content, gc, 4, "Horaires :",      isAdd ? "" : activity.getSchedule());

        // Buttons
        gc.gridx = 0; gc.gridy = 5; gc.gridwidth = 2;
        gc.insets = new Insets(20, 4, 4, 4);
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
            String name     = nameField.getText().trim();
            String desc     = descField.getText().trim();
            int capacity    = Integer.parseInt(capacityField.getText().trim());
            String schedule = scheduleField.getText().trim();

            if (name.isEmpty() || desc.isEmpty() || schedule.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Tous les champs doivent être remplis.",
                        "Champs manquants", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (isAdd) {
                parent.controller.addActivity(new Activity(0, name, desc, capacity, schedule));
            } else {
                activity.setName(name);
                activity.setDescription(desc);
                activity.setMaxCapacity(capacity);
                activity.setSchedule(schedule);
                parent.controller.updateActivity(activity);
            }
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La capacité maximale doit être un entier.",
                    "Erreur de format", JOptionPane.ERROR_MESSAGE);
        }
    }
}