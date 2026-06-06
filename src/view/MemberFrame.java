package view;

import controller.MemberController;
import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MemberFrame extends JFrame {
    private MemberController controller;
    private Member currentMember;
    private DataStore dataStore;

    private JTable availableTable, myRegTable;
    private AvailableTableModel availableTableModel;
    private MyRegTableModel myRegTableModel;

    public MemberFrame(Member member) {
        this.currentMember = member;
        this.dataStore     = DataStore.getInstance();
        this.controller    = new MemberController(this, member);

        setTitle("Espace Membre – " + member.getFirstName() + " " + member.getLastName());
        setSize(1000, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_DARK);

        // ── Top bar ───────────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UITheme.BG_DARK);
        topBar.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel welcome = new JLabel("" + member.getFirstName() + " " + member.getLastName());
        welcome.setFont(UITheme.FONT_TITLE);
        welcome.setForeground(UITheme.TEXT_PRIMARY);

        JButton logoutBtn = UITheme.secondaryButton("Deconnexion");
        logoutBtn.addActionListener(e -> logout());

        topBar.add(welcome,   BorderLayout.WEST);
        topBar.add(logoutBtn, BorderLayout.EAST);

        JSeparator divider = new JSeparator();
        divider.setForeground(UITheme.BORDER);

        // ── Tabs ──────────────────────────────────────────────────────────
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(UITheme.BG_DARK);
        tabs.addTab("Activites disponibles", createAvailablePanel());
        tabs.addTab("Mes inscriptions",       createMyRegPanel());
        tabs.addTab("Mon compte",             createAccountPanel());

        // ── Layout ────────────────────────────────────────────────────────
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(UITheme.BG_DARK);
        content.add(divider, BorderLayout.NORTH);
        content.add(tabs,    BorderLayout.CENTER);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_DARK);
        root.add(topBar,   BorderLayout.NORTH);
        root.add(content,  BorderLayout.CENTER);

        setContentPane(root);
        setVisible(true);
    }

    private void logout() {
        int ok = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment vous déconnecter ?",
                "Déconnexion", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) { dispose(); new LoginFrame(); }
    }

    // ── Activités disponibles ─────────────────────────────────────────────────

    private JPanel createAvailablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        availableTableModel = new AvailableTableModel();
        availableTable = new JTable(availableTableModel);
        UITheme.styleTable(availableTable);
        panel.add(UITheme.scrollPane(availableTable), BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        south.setBackground(UITheme.BG_DARK);
        JButton regBtn = UITheme.primaryButton("+ S'inscrire a l'activite selectionnee");
        regBtn.addActionListener(e -> {
            int row = availableTable.getSelectedRow();
            if (row >= 0) controller.registerForActivity(availableTableModel.getActivityAt(row).getId());
            else showMessage("Veuillez sélectionner une activité.");
        });
        south.add(regBtn);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    // ── Mes inscriptions ──────────────────────────────────────────────────────

    private JPanel createMyRegPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        myRegTableModel = new MyRegTableModel();
        myRegTable = new JTable(myRegTableModel);
        UITheme.styleTable(myRegTable);
        myRegTable.getColumnModel().getColumn(2)
                .setCellRenderer(new AdminFrame.StatusCellRenderer());
        panel.add(UITheme.scrollPane(myRegTable), BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        south.setBackground(UITheme.BG_DARK);
        JButton cancelBtn = UITheme.dangerButton("Annuler l'inscription (si en attente)");
        cancelBtn.addActionListener(e -> {
            int row = myRegTable.getSelectedRow();
            if (row >= 0) controller.cancelRegistration(myRegTableModel.getRegistrationAt(row).getId());
            else showMessage("Veuillez sélectionner une inscription.");
        });
        south.add(cancelBtn);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    // ── Mon compte ────────────────────────────────────────────────────────────

    private JPanel createAccountPanel() {
        // Outer wrapper centered
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(UITheme.BG_DARK);

        JPanel card = UITheme.surfacePanel(new GridBagLayout());
        card.setPreferredSize(new Dimension(480, 400));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets  = new Insets(6, 8, 6, 8);
        gc.fill    = GridBagConstraints.HORIZONTAL;
        gc.anchor  = GridBagConstraints.WEST;

        String[][] rows = {
            {"Nom",             currentMember.getLastName()},
            {"Prénom",          currentMember.getFirstName()},
            {"Date naissance",  currentMember.getBirthDate().toString()},
            {"Adresse",         currentMember.getAddress()},
            {"Téléphone",       currentMember.getPhone()},
            {"Email",           currentMember.getEmail()},
            {"Poids",           currentMember.getWeight() + " kg"},
        };

        for (int i = 0; i < rows.length; i++) {
            gc.gridx = 0; gc.gridy = i; gc.weightx = 0.3;
            JLabel lbl = UITheme.formLabel(rows[i][0] + " :");
            card.add(lbl, gc);

            gc.gridx = 1; gc.weightx = 0.7;
            JLabel val = new JLabel(rows[i][1]);
            val.setFont(UITheme.FONT_BODY);
            val.setForeground(UITheme.TEXT_PRIMARY);
            card.add(val, gc);
        }

        // Change password button
        gc.gridx = 0; gc.gridy = rows.length;
        gc.gridwidth = 2; gc.weightx = 1.0;
        gc.insets = new Insets(20, 8, 6, 8);
        JButton changePwdBtn = UITheme.secondaryButton("Changer mon mot de passe");
        changePwdBtn.addActionListener(e -> new ChangePasswordDialog(this, currentMember));
        card.add(changePwdBtn, gc);

        outer.add(card);
        return outer;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    public void refreshData() {
        availableTableModel.fireTableDataChanged();
        myRegTableModel.fireTableDataChanged();
    }

    public void showMessage(String msg) { JOptionPane.showMessageDialog(this, msg); }
    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    // ── Table models ──────────────────────────────────────────────────────────

    class AvailableTableModel extends AbstractTableModel {
        private final String[] cols = {"ID", "Nom", "Description", "Horaires", "Places restantes"};
        public int getRowCount()    { return dataStore.getAllActivities().size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            Activity a     = dataStore.getAllActivities().get(row);
            int accepted   = dataStore.getAcceptedCountForActivity(a.getId());
            switch (col) {
                case 0: return a.getId();
                case 1: return a.getName();
                case 2: return a.getDescription();
                case 3: return a.getSchedule();
                case 4: return (a.getMaxCapacity() - accepted);
                default: return null;
            }
        }
        public Activity getActivityAt(int row) { return dataStore.getAllActivities().get(row); }
    }

    class MyRegTableModel extends AbstractTableModel {
        private final String[] cols = {"ID", "Activité", "Statut", "Date d'inscription"};
        private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        public int getRowCount() {
            return dataStore.getRegistrationsByMember(currentMember.getId()).size();
        }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            List<Registration> list = dataStore.getRegistrationsByMember(currentMember.getId());
            Registration r = list.get(row);
            Activity a     = dataStore.getActivityById(r.getActivityId());
            switch (col) {
                case 0: return r.getId();
                case 1: return (a != null) ? a.getName() : "?";
                case 2: return r.getStatus().toString();
                case 3: return r.getRegistrationDate().format(fmt);
                default: return null;
            }
        }
        public Registration getRegistrationAt(int row) {
            return dataStore.getRegistrationsByMember(currentMember.getId()).get(row);
        }
    }
}