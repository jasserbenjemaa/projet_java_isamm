package view;

import controller.AdminController;
import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AdminFrame extends JFrame {
    AdminController controller;
    private DataStore dataStore;

    private JTable membersTable, activitiesTable, registrationsTable;
    private MembersTableModel membersTableModel;
    private ActivitiesTableModel activitiesTableModel;
    private RegistrationsTableModel registrationsTableModel;

    public AdminFrame() {
        setTitle("Administrateur – Gestion du Club Sportif");
        setSize(1150, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_DARK);

        controller = new AdminController(this);
        dataStore  = DataStore.getInstance();

        // ── Top bar ───────────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UITheme.BG_DARK);
        topBar.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel appTitle = new JLabel("Administration");
        appTitle.setFont(UITheme.FONT_TITLE);
        appTitle.setForeground(UITheme.TEXT_PRIMARY);

        JButton logoutBtn = UITheme.secondaryButton("Deconnexion");
        logoutBtn.addActionListener(e -> logout());

        topBar.add(appTitle,  BorderLayout.WEST);
        topBar.add(logoutBtn, BorderLayout.EAST);

        JSeparator divider = new JSeparator();
        divider.setForeground(UITheme.BORDER);

        // ── Tabs ──────────────────────────────────────────────────────────
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(UITheme.BG_DARK);
        tabs.setForeground(UITheme.TEXT_SECONDARY);
        tabs.addTab("Membres",      createMembersPanel());
        tabs.addTab("Activites",    createActivitiesPanel());
        tabs.addTab("Inscriptions", createRegistrationsPanel());
        tabs.addTab("Statistiques", createStatsPanel());

        // ── Layout ────────────────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_DARK);
        root.add(topBar,  BorderLayout.NORTH);
        root.add(divider, BorderLayout.CENTER);   // tiny separator row
        // We need tabs in CENTER but divider is already there; wrap:
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(UITheme.BG_DARK);
        content.add(divider, BorderLayout.NORTH);
        content.add(tabs,    BorderLayout.CENTER);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        setVisible(true);
    }

    // ── Logout ────────────────────────────────────────────────────────────────

    private void logout() {
        int ok = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment vous déconnecter ?",
                "Déconnexion", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) { dispose(); new LoginFrame(); }
    }

    // ── Membres tab ───────────────────────────────────────────────────────────

    private JPanel createMembersPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        membersTableModel = new MembersTableModel();
        membersTable = new JTable(membersTableModel);
        UITheme.styleTable(membersTable);
        panel.add(UITheme.scrollPane(membersTable), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnPanel.setBackground(UITheme.BG_DARK);

        JButton addBtn  = UITheme.primaryButton("+ Ajouter");
        JButton editBtn = UITheme.secondaryButton("Modifier");
        JButton delBtn  = UITheme.dangerButton("Supprimer");

        btnPanel.add(addBtn);
        btnPanel.add(editBtn);
        btnPanel.add(delBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> new AddEditMemberDialog(this, null, true));
        editBtn.addActionListener(e -> {
            int row = membersTable.getSelectedRow();
            if (row >= 0) new AddEditMemberDialog(this, membersTableModel.getMemberAt(row), false);
            else showMessage("Sélectionnez un membre.");
        });
        delBtn.addActionListener(e -> {
            int row = membersTable.getSelectedRow();
            if (row >= 0) {
                int ok = JOptionPane.showConfirmDialog(this,
                        "Supprimer ce membre ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION)
                    controller.deleteMember(membersTableModel.getMemberAt(row).getId());
            }
        });
        return panel;
    }

    // ── Activités tab ─────────────────────────────────────────────────────────

    private JPanel createActivitiesPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        activitiesTableModel = new ActivitiesTableModel();
        activitiesTable = new JTable(activitiesTableModel);
        UITheme.styleTable(activitiesTable);
        panel.add(UITheme.scrollPane(activitiesTable), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnPanel.setBackground(UITheme.BG_DARK);

        JButton addBtn  = UITheme.primaryButton("+ Ajouter");
        JButton editBtn = UITheme.secondaryButton("Modifier");
        JButton delBtn  = UITheme.dangerButton("Supprimer");

        btnPanel.add(addBtn);
        btnPanel.add(editBtn);
        btnPanel.add(delBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> new AddEditActivityDialog(this, null, true));
        editBtn.addActionListener(e -> {
            int row = activitiesTable.getSelectedRow();
            if (row >= 0) new AddEditActivityDialog(this, activitiesTableModel.getActivityAt(row), false);
        });
        delBtn.addActionListener(e -> {
            int row = activitiesTable.getSelectedRow();
            if (row >= 0) {
                int ok = JOptionPane.showConfirmDialog(this,
                        "Supprimer cette activité ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION)
                    controller.deleteActivity(activitiesTableModel.getActivityAt(row).getId());
            }
        });
        return panel;
    }

    // ── Inscriptions tab ──────────────────────────────────────────────────────

    private JPanel createRegistrationsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        registrationsTableModel = new RegistrationsTableModel();
        registrationsTable = new JTable(registrationsTableModel);
        UITheme.styleTable(registrationsTable);

        // Color-code status column (col 3)
        registrationsTable.getColumnModel().getColumn(3).setCellRenderer(new StatusCellRenderer());

        panel.add(UITheme.scrollPane(registrationsTable), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnPanel.setBackground(UITheme.BG_DARK);

        JButton acceptBtn = UITheme.successButton("Accepter");
        JButton refuseBtn = UITheme.dangerButton("Refuser");
        JButton delBtn    = UITheme.secondaryButton("Supprimer");

        btnPanel.add(acceptBtn);
        btnPanel.add(refuseBtn);
        btnPanel.add(delBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        acceptBtn.addActionListener(e -> {
            int row = registrationsTable.getSelectedRow();
            if (row >= 0) controller.acceptRegistration(registrationsTableModel.getRegistrationAt(row).getId());
            else showMessage("Sélectionnez une inscription.");
        });
        refuseBtn.addActionListener(e -> {
            int row = registrationsTable.getSelectedRow();
            if (row >= 0) controller.refuseRegistration(registrationsTableModel.getRegistrationAt(row).getId());
        });
        delBtn.addActionListener(e -> {
            int row = registrationsTable.getSelectedRow();
            if (row >= 0) controller.deleteRegistration(registrationsTableModel.getRegistrationAt(row).getId());
        });
        return panel;
    }

    // ── Statistics tab ────────────────────────────────────────────────────────

    private JPanel createStatsPanel() {
        // BoxLayout keeps buttons at natural height instead of stretching to fill the tab
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UITheme.BG_DARK);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JButton fullActivitiesBtn = UITheme.secondaryButton("Afficher les activites completes");
        JButton mostActiveBtn     = UITheme.secondaryButton("Top 5 membres les plus actifs");
        JButton statsBtn          = UITheme.primaryButton("Statistiques detaillees");
        JButton pdfBtn            = UITheme.primaryButton("Generer carte membre (PDF)");

        Dimension btnSize = new Dimension(Integer.MAX_VALUE, 42);
        fullActivitiesBtn.setMaximumSize(btnSize);
        mostActiveBtn.setMaximumSize(btnSize);
        statsBtn.setMaximumSize(btnSize);
        pdfBtn.setMaximumSize(btnSize);

        fullActivitiesBtn.addActionListener(e -> {
            List<Activity> full = dataStore.getFullActivities();
            if (full.isEmpty()) showMessage("Aucune activite complete.");
            else {
                StringBuilder sb = new StringBuilder("Activites completes :\n\n");
                full.forEach(a -> sb.append("- ").append(a.getName())
                        .append("  (capacite : ").append(a.getMaxCapacity()).append(")\n"));
                JOptionPane.showMessageDialog(this, sb.toString(), "Activites completes",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        mostActiveBtn.addActionListener(e -> {
            List<Member> active = dataStore.getMostActiveMembers();
            if (active.isEmpty()) showMessage("Aucune donnee disponible.");
            else {
                StringBuilder sb = new StringBuilder("Top 5 membres les plus actifs :\n\n");
                active.forEach(m -> sb.append("- ").append(m.getFirstName())
                        .append(" ").append(m.getLastName()).append("\n"));
                JOptionPane.showMessageDialog(this, sb.toString(), "Membres actifs",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        statsBtn.addActionListener(e -> new StatisticsDialog(this));

        pdfBtn.addActionListener(e -> {
            int row = membersTable.getSelectedRow();
            if (row < 0) {
                showMessage("Selectionnez d'abord un membre dans l'onglet Membres.");
                return;
            }
            Member m = membersTableModel.getMemberAt(row);
            try {
                PdfMembershipCard.generate(m);
                showMessage("Carte membre generee : data/cards/member_" + m.getId() + ".pdf");
            } catch (Exception ex) {
                showError("Erreur lors de la generation PDF : " + ex.getMessage());
            }
        });

        panel.add(fullActivitiesBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(mostActiveBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(statsBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(pdfBtn);
        panel.add(Box.createVerticalGlue());  // pushes buttons to the top
        return panel;
    }

    // ── Public refresh helpers ────────────────────────────────────────────────

    public void refreshMembersTable()      { membersTableModel.fireTableDataChanged(); }
    public void refreshActivitiesTable()   { activitiesTableModel.fireTableDataChanged(); }
    public void refreshRegistrationsTable(){ registrationsTableModel.fireTableDataChanged(); }
    public void showMessage(String msg)    { JOptionPane.showMessageDialog(this, msg); }
    public void showError(String msg)      {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    // ── Status cell renderer ──────────────────────────────────────────────────

    static class StatusCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable t, Object val,
                boolean sel, boolean foc, int row, int col) {
            super.getTableCellRendererComponent(t, val, sel, foc, row, col);
            setBackground(sel ? UITheme.BG_SELECTED : UITheme.BG_SURFACE);
            String s = val != null ? val.toString() : "";
            switch (s) {
                case "ACCEPTED": setForeground(UITheme.SUCCESS);  break;
                case "REFUSED":  setForeground(UITheme.DANGER);   break;
                default:         setForeground(UITheme.WARNING);  break; // PENDING
            }
            setFont(UITheme.FONT_LABEL);
            setBorder(new EmptyBorder(0, 8, 0, 8));
            return this;
        }
    }

    // ── Table models ──────────────────────────────────────────────────────────

    class MembersTableModel extends AbstractTableModel {
        private final String[] cols = {"ID", "Login", "Nom", "Prénom", "Email", "Téléphone"};
        public int getRowCount()    { return dataStore.getAllMembers().size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            Member m = dataStore.getAllMembers().get(row);
            switch (col) {
                case 0: return m.getId();
                case 1: return m.getLogin();
                case 2: return m.getLastName();
                case 3: return m.getFirstName();
                case 4: return m.getEmail();
                case 5: return m.getPhone();
                default: return null;
            }
        }
        public Member getMemberAt(int row) { return dataStore.getAllMembers().get(row); }
    }

    class ActivitiesTableModel extends AbstractTableModel {
        private final String[] cols = {"ID", "Nom", "Description", "Capacité max", "Participants", "Horaires"};
        public int getRowCount()    { return dataStore.getAllActivities().size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            Activity a = dataStore.getAllActivities().get(row);
            switch (col) {
                case 0: return a.getId();
                case 1: return a.getName();
                case 2: return a.getDescription();
                case 3: return a.getMaxCapacity();
                case 4: return dataStore.getParticipantCount(a.getId());
                case 5: return a.getSchedule();
                default: return null;
            }
        }
        public Activity getActivityAt(int row) { return dataStore.getAllActivities().get(row); }
    }

    class RegistrationsTableModel extends AbstractTableModel {
        private final String[] cols = {"ID", "Membre", "Activité", "Statut", "Date d'inscription"};
        private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        public int getRowCount()    { return dataStore.getAllRegistrations().size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int col) { return cols[col]; }
        public Object getValueAt(int row, int col) {
            Registration r = dataStore.getAllRegistrations().get(row);
            Member   m = dataStore.getMemberById(r.getMemberId());
            Activity a = dataStore.getActivityById(r.getActivityId());
            switch (col) {
                case 0: return r.getId();
                case 1: return (m != null) ? m.getFirstName() + " " + m.getLastName() : "?";
                case 2: return (a != null) ? a.getName() : "?";
                case 3: return r.getStatus().toString();
                case 4: return r.getRegistrationDate().format(fmt);
                default: return null;
            }
        }
        public Registration getRegistrationAt(int row) {
            return dataStore.getAllRegistrations().get(row);
        }
    }
}