package view;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Central theme / style constants for the Club Sportif application.
 *
 * Palette  – dark navy background, crisp white surfaces, vivid coral accent
 *   BG_DARK   #1A1F36   – app background
 *   BG_SURFACE #242A45  – panels, tables
 *   BG_ROW_ALT #2C3357  – alternate table row
 *   ACCENT    #F05E40   – coral / salmon call-to-action
 *   ACCENT2   #3DD9C4   – teal secondary accent
 *   TEXT_PRI  #EAEDF7   – primary text
 *   TEXT_SEC  #8B91B4   – muted / label text
 *   SUCCESS   #3ECF8E   – green (accepted)
 *   WARNING   #F7C948   – amber (pending)
 *   DANGER    #F05E40   – red-ish (refused / delete)
 *   BORDER    #36405F   – subtle border
 */
public final class UITheme {

    // ── Colours ──────────────────────────────────────────────────────────────

    public static final Color BG_DARK      = new Color(0x1A1F36);
    public static final Color BG_SURFACE   = new Color(0x242A45);
    public static final Color BG_ROW_ALT   = new Color(0x2C3357);
    public static final Color BG_HOVER     = new Color(0x323A60);
    public static final Color BG_SELECTED  = new Color(0x3D4A7A);

    public static final Color ACCENT       = new Color(0xF05E40);
    public static final Color ACCENT_HOVER = new Color(0xFF7A5C);
    public static final Color ACCENT2      = new Color(0x3DD9C4);

    public static final Color TEXT_PRIMARY  = new Color(0xEAEDF7);
    public static final Color TEXT_SECONDARY= new Color(0x8B91B4);
    public static final Color TEXT_INVERSE  = new Color(0xFFFFFF);

    public static final Color SUCCESS  = new Color(0x3ECF8E);
    public static final Color WARNING  = new Color(0xF7C948);
    public static final Color DANGER   = new Color(0xF05E40);

    public static final Color BORDER   = new Color(0x36405F);

    // ── Fonts ────────────────────────────────────────────────────────────────

    /** Attempt to load a system font; fall back gracefully. */
    private static Font resolve(String preferred, int style, int size) {
        Font f = new Font(preferred, style, size);
        if (f.getFamily().equalsIgnoreCase(preferred)) return f;
        // Fallback chain
        for (String name : new String[]{"Segoe UI", "Calibri", "Helvetica Neue", "SansSerif"}) {
            f = new Font(name, style, size);
            if (!f.getFamily().equalsIgnoreCase("Dialog")) return f;
        }
        return new Font(Font.SANS_SERIF, style, size);
    }

    public static final Font FONT_TITLE   = resolve("Segoe UI", Font.BOLD,  22);
    public static final Font FONT_HEADING = resolve("Segoe UI", Font.BOLD,  14);
    public static final Font FONT_BODY    = resolve("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL   = resolve("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_LABEL   = resolve("Segoe UI", Font.BOLD,  12);
    public static final Font FONT_MONO    = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    // ── UIManager defaults ────────────────────────────────────────────────────

    /** Call once at application startup (before any frame is created). */
    public static void apply() {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}

        // Global defaults
        UIManager.put("Panel.background",           BG_DARK);
        UIManager.put("OptionPane.background",       BG_SURFACE);
        UIManager.put("OptionPane.messageForeground",TEXT_PRIMARY);

        // Tabbed pane
        UIManager.put("TabbedPane.background",       BG_DARK);
        UIManager.put("TabbedPane.foreground",        TEXT_SECONDARY);
        UIManager.put("TabbedPane.selected",          BG_SURFACE);
        UIManager.put("TabbedPane.selectedForeground",TEXT_PRIMARY);
        UIManager.put("TabbedPane.contentBorderInsets", new Insets(0,0,0,0));
        UIManager.put("TabbedPane.tabInsets",          new Insets(8,16,8,16));
        UIManager.put("TabbedPane.font",               FONT_LABEL);

        // Table
        UIManager.put("Table.background",            BG_SURFACE);
        UIManager.put("Table.foreground",             TEXT_PRIMARY);
        UIManager.put("Table.gridColor",              BORDER);
        UIManager.put("Table.selectionBackground",    BG_SELECTED);
        UIManager.put("Table.selectionForeground",    TEXT_PRIMARY);
        UIManager.put("Table.font",                   FONT_BODY);
        UIManager.put("TableHeader.background",       BG_DARK);
        UIManager.put("TableHeader.foreground",       TEXT_SECONDARY);
        UIManager.put("TableHeader.font",             FONT_LABEL);
        UIManager.put("TableHeader.cellBorder",
                BorderFactory.createMatteBorder(0,0,2,1, BORDER));

        // ScrollPane
        UIManager.put("ScrollPane.background",        BG_SURFACE);
        UIManager.put("ScrollBar.background",         BG_DARK);
        UIManager.put("ScrollBar.thumb",              BORDER);
        UIManager.put("ScrollBar.thumbHighlight",     BG_HOVER);
        UIManager.put("ScrollBar.track",              BG_DARK);
        UIManager.put("ScrollBar.trackHighlight",     BG_DARK);
        UIManager.put("ScrollBar.width",              8);

        // Text fields
        UIManager.put("TextField.background",         BG_DARK);
        UIManager.put("TextField.foreground",         TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground",    ACCENT2);
        UIManager.put("TextField.border",
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(5, 8, 5, 8)));
        UIManager.put("TextField.font",               FONT_BODY);
        UIManager.put("PasswordField.background",     BG_DARK);
        UIManager.put("PasswordField.foreground",     TEXT_PRIMARY);
        UIManager.put("PasswordField.caretForeground",ACCENT2);
        UIManager.put("PasswordField.border",
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(5, 8, 5, 8)));
        UIManager.put("PasswordField.font",           FONT_BODY);

        // Label
        UIManager.put("Label.foreground",             TEXT_PRIMARY);
        UIManager.put("Label.font",                   FONT_BODY);

        // Dialog
        UIManager.put("Dialog.background",            BG_SURFACE);

        // OptionPane buttons
        UIManager.put("OptionPane.buttonFont",        FONT_LABEL);
        UIManager.put("Button.background",            BG_SURFACE);
        UIManager.put("Button.foreground",            TEXT_PRIMARY);
        UIManager.put("Button.font",                  FONT_LABEL);
        UIManager.put("Button.border",
                BorderFactory.createCompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(6, 14, 6, 14)));
        UIManager.put("Button.focus",                 new Color(0, 0, 0, 0));

        // TextArea (statistics)
        UIManager.put("TextArea.background",          BG_SURFACE);
        UIManager.put("TextArea.foreground",          TEXT_PRIMARY);
        UIManager.put("TextArea.font",                FONT_MONO);
        UIManager.put("TextArea.caretForeground",     ACCENT2);
    }

    // ── Factory helpers ──────────────────────────────────────────────────────

    /** Primary accent button (coral). */
    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, ACCENT, ACCENT_HOVER, TEXT_INVERSE);
        return btn;
    }

    /** Secondary / neutral button. */
    public static JButton secondaryButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, BG_SURFACE, BG_HOVER, TEXT_PRIMARY);
        btn.setBorder(new CompoundBorder(new LineBorder(BORDER, 1, true), new EmptyBorder(7, 16, 7, 16)));
        return btn;
    }

    /** Danger (delete/refuse) button. */
    public static JButton dangerButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(0x6B2020), new Color(0x8B2020), new Color(0xFFAAAA));
        return btn;
    }

    /** Success (accept) button. */
    public static JButton successButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(0x1A5C3A), new Color(0x217A4D), new Color(0xAAFFD5));
        return btn;
    }

    private static void styleButton(JButton btn, Color bg, Color hoverBg, Color fg) {
        btn.setFont(FONT_LABEL);
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setOpaque(true);
        btn.setBorderPainted(true);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new CompoundBorder(new LineBorder(bg.brighter(), 1, true), new EmptyBorder(7, 16, 7, 16)));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hoverBg); }
            public void mouseExited (MouseEvent e) { btn.setBackground(bg);      }
        });
    }

    /** A styled text field. */
    public static JTextField textField(String initial) {
        JTextField f = new JTextField(initial);
        f.setBackground(BG_DARK);
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(ACCENT2);
        f.setFont(FONT_BODY);
        f.setBorder(new CompoundBorder(new LineBorder(BORDER, 1, true), new EmptyBorder(5, 8, 5, 8)));
        return f;
    }

    /** A styled password field. */
    public static JPasswordField passwordField() {
        JPasswordField f = new JPasswordField();
        f.setBackground(BG_DARK);
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(ACCENT2);
        f.setFont(FONT_BODY);
        f.setBorder(new CompoundBorder(new LineBorder(BORDER, 1, true), new EmptyBorder(5, 8, 5, 8)));
        return f;
    }

    /** Label styled as a form field label. */
    public static JLabel formLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL);
        l.setForeground(TEXT_SECONDARY);
        return l;
    }

    /** Card / surface panel with rounded border. */
    public static JPanel surfacePanel(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(BG_SURFACE);
        p.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(16, 16, 16, 16)));
        return p;
    }

    /** Styled JScrollPane. */
    public static JScrollPane scrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBackground(BG_SURFACE);
        sp.getViewport().setBackground(BG_SURFACE);
        sp.setBorder(new LineBorder(BORDER, 1));
        sp.getVerticalScrollBar().setBackground(BG_DARK);
        sp.getHorizontalScrollBar().setBackground(BG_DARK);
        return sp;
    }

    /** Style a JTable consistently. */
    public static void styleTable(JTable table) {
        table.setBackground(BG_SURFACE);
        table.setForeground(TEXT_PRIMARY);
        table.setFont(FONT_BODY);
        table.setRowHeight(32);
        table.setGridColor(BORDER);
        table.setSelectionBackground(BG_SELECTED);
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.getTableHeader().setBackground(BG_DARK);
        table.getTableHeader().setForeground(TEXT_SECONDARY);
        table.getTableHeader().setFont(FONT_LABEL);
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT));
        table.setFillsViewportHeight(true);
    }

    /** Panel with a dark horizontal header band. */
    public static JPanel headerBand(String title) {
        JPanel band = new JPanel(new BorderLayout());
        band.setBackground(BG_DARK);
        band.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel lbl = new JLabel(title);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(TEXT_PRIMARY);
        band.add(lbl, BorderLayout.WEST);
        return band;
    }
}