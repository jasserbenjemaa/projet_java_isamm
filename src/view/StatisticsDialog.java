package view;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class StatisticsDialog extends JDialog {

    public StatisticsDialog(AdminFrame parent) {
        super(parent, "Statistiques detaillees", true);
        setSize(520, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_SURFACE);

        DataStore ds     = DataStore.getInstance();
        Activity popular = ds.getMostPopularActivity();

        long accepted = ds.getAllRegistrations().stream()
                .filter(r -> r.getStatus() == RegistrationStatus.ACCEPTED).count();
        long pending  = ds.getAllRegistrations().stream()
                .filter(r -> r.getStatus() == RegistrationStatus.PENDING).count();
        long refused  = ds.getAllRegistrations().stream()
                .filter(r -> r.getStatus() == RegistrationStatus.REFUSED).count();

        JPanel content = new JPanel(new BorderLayout(0, 16));
        content.setBackground(UITheme.BG_SURFACE);
        content.setBorder(new EmptyBorder(20, 24, 16, 24));

        // Title
        JLabel title = new JLabel("Statistiques du club");
        title.setFont(UITheme.FONT_HEADING);
        title.setForeground(UITheme.ACCENT);
        content.add(title, BorderLayout.NORTH);

        // 3x2 grid of stat cards
        JPanel grid = new JPanel(new GridLayout(3, 2, 10, 10));
        grid.setBackground(UITheme.BG_SURFACE);

        grid.add(statCard("Activite populaire",
                popular != null ? popular.getName() : "-", UITheme.ACCENT2));
        grid.add(statCard("Membres inscrits",
                String.valueOf(ds.getAllMembers().size()), UITheme.TEXT_PRIMARY));
        grid.add(statCard("Activites",
                String.valueOf(ds.getAllActivities().size()), UITheme.TEXT_PRIMARY));
        grid.add(statCard("Inscriptions acceptees",
                String.valueOf(accepted), UITheme.SUCCESS));
        grid.add(statCard("Inscriptions en attente",
                String.valueOf(pending), UITheme.WARNING));
        grid.add(statCard("Inscriptions refusees",
                String.valueOf(refused), UITheme.DANGER));

        content.add(grid, BorderLayout.CENTER);

        // Close button
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setBackground(UITheme.BG_SURFACE);
        JButton closeBtn = UITheme.primaryButton("Fermer");
        closeBtn.addActionListener(e -> dispose());
        south.add(closeBtn);
        content.add(south, BorderLayout.SOUTH);

        setContentPane(content);
        setVisible(true);
    }

    private JPanel statCard(String label, String value, Color valueColor) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(UITheme.BG_DARK);
        card.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font(Font.DIALOG, Font.PLAIN, 11));
        lbl.setForeground(UITheme.TEXT_SECONDARY);

        // Use Font.DIALOG at a fixed size — guaranteed to have digit glyphs on every JVM
        JLabel val = new JLabel(value);
        val.setFont(new Font(Font.DIALOG, Font.BOLD, 26));
        val.setForeground(valueColor);

        card.add(lbl, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        return card;
    }
}