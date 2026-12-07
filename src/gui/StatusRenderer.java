package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StatusRenderer extends DefaultTableCellRenderer {
    private Color pillFill = Color.WHITE;
    private boolean pill = false;

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
        setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 8));
        setBackground(isSelected ? UIStyle.SOFT : (row % 2 == 0 ? Color.WHITE : UIStyle.ROW_ALT));
        setForeground(UIStyle.TEXT);
        pill = false;
        if ("Status".equals(table.getColumnName(column)) && value != null) {
            pill = true;
            setHorizontalAlignment(CENTER);
            setForeground(Color.WHITE);
            pillFill = UIStyle.statusColor(value.toString());
        } else {
            setHorizontalAlignment(LEFT);
        }
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (!pill) {
            super.paintComponent(g);
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());
        FontMetrics fm = g2.getFontMetrics(UIStyle.SMALL_BOLD);
        int w = fm.stringWidth(getText()) + 20;
        int h = 22;
        int x = (getWidth() - w) / 2;
        int y = (getHeight() - h) / 2;
        g2.setColor(pillFill);
        g2.fillRoundRect(x, y, w, h, h, h);
        g2.setColor(Color.WHITE);
        g2.setFont(UIStyle.SMALL_BOLD);
        g2.drawString(getText(), x + 10, y + (h + fm.getAscent() - fm.getDescent()) / 2);
        g2.dispose();
    }
}