package gui;

import javax.swing.*;
import java.awt.*;
import model.FoundItem;
import manager.ItemManager;
import manager.UserManager;

public class ReportFoundFrame {
    private JFrame frame;
    private ItemForm form;
    private JComboBox<String> cbDropOff;

    public ReportFoundFrame() {
        frame = UIStyle.createFrame("Report Found Item", 420, 680);
        frame.add(UIStyle.createHeader("Report Found Item"), BorderLayout.NORTH);

        form = new ItemForm();

        cbDropOff = UIStyle.styleCombo(new JComboBox<>(new String[] {
                "FTSM Office",
                "Library Counter",
                "College Office",
                "Security Office"
        }));

        form.addRow("Handed over to:", cbDropOff);

        JPanel content = UIStyle.createContentPanel(new BorderLayout());
        content.add(form.getPanel(), BorderLayout.NORTH);
        frame.add(content, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        buttons.setBackground(UIStyle.BACKGROUND);
        buttons.setBorder(BorderFactory.createEmptyBorder(4, 22, 22, 22));

        JButton btnBack = UIStyle.createOutlineButton("Back", UIStyle.ACCENT);
        JButton btnSubmit = UIStyle.createButton("Post", UIStyle.ACCENT);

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

        FoundItem item = new FoundItem(form.getItemName(), form.getCategory(),
                form.getItemLocation(), form.getDate(), form.getDescription(),
                UserManager.getCurrentUser().getUsername(),
                (String) cbDropOff.getSelectedItem());

        ItemManager.addItem(item);

        JOptionPane.showMessageDialog(frame, "Found item reported. ID: #" + item.getId()
                + "\nPlease hand the item over to: " + item.getDropOffPoint());

        form.clear();
    }
}