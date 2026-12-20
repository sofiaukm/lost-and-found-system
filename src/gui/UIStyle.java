package gui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import model.Item;

public class UIStyle {
    public static final Color PRIMARY = new Color(110, 146, 194);
    public static final Color PRIMARY_DARK = new Color(76, 110, 158);
    public static final Color ACCENT = new Color(242, 137, 94);
    public static final Color BACKGROUND = new Color(238, 243, 249);
    public static final Color SOFT = new Color(225, 234, 245);
    public static final Color ROW_ALT = new Color(247, 250, 253);
    public static final Color LINE = new Color(214, 224, 236);
    public static final Color TEXT = new Color(43, 58, 78);
    public static final Color MUTED = new Color(140, 154, 174);
    public static final Color SUCCESS = new Color(91, 170, 127);
    public static final Color DANGER = new Color(224, 108, 108);
    public static final Color WARNING = new Color(232, 176, 74);
    public static final Color NEUTRAL = new Color(150, 162, 178);

    public static final Font LOGO_FONT = new Font("SansSerif", Font.PLAIN, 34);
    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 20);
    public static final Font SUBTITLE_FONT = new Font("SansSerif", Font.BOLD, 15);
    public static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 14);
    public static final Font SMALL_FONT = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font SMALL_BOLD = new Font("SansSerif", Font.BOLD, 12);

    public static JFrame createFrame(String screenName, int width, int height) {
        JFrame frame = new JFrame("Campus Lost & Found - " + screenName);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND);
        if (width <= 420) {
            frame.setResizable(false);
        }
        return frame;
    }

    public static JPanel createHeader(String text) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(18, 22, 6, 22));
        JLabel title = new JLabel(text);
        title.setFont(TITLE_FONT);
        title.setForeground(PRIMARY_DARK);
        header.add(title, BorderLayout.WEST);
        return header;
    }

    public static JLabel createLogo(Color color) {
        JLabel logo = new JLabel("Lost & Found");
        logo.setFont(LOGO_FONT);
        logo.setForeground(color);
        return logo;
    }

    public static JPanel createContentPanel(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        return panel;
    }

    public static RoundedPanel createCard(LayoutManager layout) {
        RoundedPanel card = new RoundedPanel(layout, Color.WHITE, 26);
        card.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        return card;
    }

    public static JPanel createButtonBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        bar.setBackground(BACKGROUND);
        bar.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 12));
        return bar;
    }

    public static JButton createButton(String text, Color color) {
        return new RoundedButton(text, color);
    }

    public static JButton createOutlineButton(String text, Color color) {
        return new RoundedButton(text, color, true);
    }

    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SMALL_BOLD);
        label.setForeground(TEXT);
        return label;
    }

    public static JLabel createMutedLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SMALL_FONT);
        label.setForeground(MUTED);
        return label;
    }

    public static Border underline() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LINE),
                BorderFactory.createEmptyBorder(6, 2, 6, 2));
    }

    public static JTextField createTextField() {
        JTextField field = new JTextField();
        styleInput(field);
        return field;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInput(field);
        return field;
    }

    public static JTextArea createTextArea(int rows) {
        JTextArea area = new JTextArea(rows, 20);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        styleInput(area);
        return area;
    }

    public static void styleInput(JComponent field) {
        field.setFont(LABEL_FONT);
        field.setForeground(TEXT);
        field.setOpaque(false);
        field.setBorder(underline());
    }

    public static <T> JComboBox<T> styleCombo(JComboBox<T> combo) {
        combo.setFont(LABEL_FONT);
        combo.setForeground(TEXT);
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createLineBorder(LINE));
        combo.setFocusable(false);
        combo.setPreferredSize(new Dimension(200, 34));
        return combo;
    }

    public static JToggleButton createChip(String text) {
        JToggleButton chip = new JToggleButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isSelected() ? PRIMARY : Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
                g2.dispose();
                setForeground(isSelected() ? Color.WHITE : PRIMARY_DARK);
                super.paintComponent(g);
            }
        };
        chip.setFont(SMALL_BOLD);
        chip.setContentAreaFilled(false);
        chip.setBorderPainted(false);
        chip.setFocusPainted(false);
        chip.setOpaque(false);
        chip.setCursor(new Cursor(Cursor.HAND_CURSOR));
        FontMetrics fm = chip.getFontMetrics(SMALL_BOLD);
        chip.setPreferredSize(new Dimension(fm.stringWidth(text) + 40, 32));
        return chip;
    }

    public static Color statusColor(String status) {
        if (status.equals(Item.LOST)) {
            return DANGER;
        } else if (status.equals(Item.FOUND)) {
            return PRIMARY;
        } else if (status.equals(Item.CLAIM_PENDING)) {
            return WARNING;
        } else if (status.equals(Item.RETURNED)) {
            return SUCCESS;
        }
        return NEUTRAL;
    }

    public static JLabel createStatusPill(String status) {
        JLabel pill = new JLabel(status, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(statusColor(getText()));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        pill.setFont(SMALL_BOLD);
        pill.setForeground(Color.WHITE);
        pill.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        return pill;
    }

    public static void styleTable(JTable table) {
        table.setFont(LABEL_FONT);
        table.setForeground(TEXT);
        table.setRowHeight(38);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(SOFT);
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);
        table.setBackground(Color.WHITE);
        table.setDefaultRenderer(Object.class, new StatusRenderer());
        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel,
                                                           boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, v, false, false, row, col);
                setFont(SMALL_BOLD);
                setForeground(MUTED);
                setBackground(Color.WHITE);
                setHorizontalAlignment("Status".equals(v) ? CENTER : LEFT);
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, LINE),
                        BorderFactory.createEmptyBorder(10, 12, 10, 8)));
                return this;
            }
        });
    }

    public static JPanel createTableCard(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        RoundedPanel card = new RoundedPanel(new BorderLayout(), Color.WHITE, 26);
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        card.add(scroll);
        JPanel wrap = createContentPanel(new BorderLayout());
        wrap.add(card);
        return wrap;
    }
}