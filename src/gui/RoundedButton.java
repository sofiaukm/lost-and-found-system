package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedButton extends JButton {
    private Color base;
    private Color hover;
    private boolean outline;
    private boolean mouseOver = false;

    public RoundedButton(String text, Color base, boolean outline) {
        super(text);
        this.base = base;
        this.hover = base.darker();
        this.outline = outline;
        setFont(UIStyle.BUTTON_FONT);
        setForeground(outline ? base : Color.WHITE);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { mouseOver = true; repaint(); }
            @Override
            public void mouseExited(MouseEvent e) { mouseOver = false; repaint(); }
        });
    }

    public RoundedButton(String text, Color base) {
        this(text, base, false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int arc = getHeight();
        if (outline) {
            g2.setColor(mouseOver ? UIStyle.SOFT : Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            g2.setColor(base);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
        } else {
            g2.setColor(!isEnabled() ? UIStyle.LINE : (mouseOver ? hover : base));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}