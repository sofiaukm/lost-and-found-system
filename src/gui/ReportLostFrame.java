package gui;

import javax.swing.*;
import java.awt.*;
import model.LostItem;
import manager.ItemManager;
import manager.UserManager;

public class ReportLostFrame {
    private JFrame frame;
    private ItemForm form;

    public ReportLostFrame() {
        frame = UIStyle.createFrame("Report Lost Item", 420, 620);
        frame.add(UIStyle.createHeader("Report Lost Item"), BorderLayout.NORTH);

        form = new ItemForm();
        JPanel content = UIStyle.createContentPanel(new BorderLayout());
        content.add(form.getPanel(), BorderLayout.NORTH);
        frame.add(content, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        buttons.setBackground(UIStyle.BACKGROUND);
        buttons.setBorder(BorderFactory.createEmptyBorder(4, 22, 22, 22));
        JButton btnBack = UIStyle.createOutlineButton("Back", UIStyle.PRIMARY);
        JButton btnSubmit = UIStyle.createButton("Post", UIStyle.PRIMARY);
        buttons.add(btnBack);
        buttons.add(btnSubmit);
        frame.add(buttons, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> frame.dispose());
        btnSubmit.addActionListener(e -> submitForm());

        frame.setVisible(true);
    }

    private void submitForm() {
        if (!form.isComplete()) {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.",
                    "Incomplete Form", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LostItem item = new LostItem(form.getItemName(), form.getCategory(),
                form.getItemLocation(), form.getDate(), form.getDescription(),
                UserManager.getCurrentUser().getUsername());

        ItemManager.addItem(item);
        JOptionPane.showMessageDialog(frame, "Lost item reported. Your item ID is #" + item.getId());
        form.clear();
    }
}