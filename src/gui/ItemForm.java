package gui;

import javax.swing.*;
import java.awt.*;
import model.Item;

public class ItemForm {
    private JPanel panel;
    private JTextField txtName;
    private JComboBox<String> cbCategory;
    private JTextField txtLocation;
    private JTextField txtDate;
    private JTextArea txtDescription;

    public ItemForm() {
        panel = UIStyle.createCard(null);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtName = UIStyle.createTextField();
        cbCategory = UIStyle.styleCombo(new JComboBox<>(Item.CATEGORIES));
        txtLocation = UIStyle.createTextField();
        txtDate = UIStyle.createTextField();
        txtDate.setText("dd/MM/yyyy");
        txtDescription = UIStyle.createTextArea(2);

        addRow("Item Name:", txtName);
        addRow("Category:", cbCategory);
        addRow("Location:", txtLocation);
        addRow("Date (dd/MM/yyyy):", txtDate);
        addRow("Description:", txtDescription);
    }

    public void addRow(String label, JComponent field) {
        JLabel lbl = UIStyle.createLabel(label);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(BorderFactory.createEmptyBorder(
                panel.getComponentCount() == 0 ? 0 : 14, 0, 2, 0));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, field.getPreferredSize().height));
        panel.add(lbl);
        panel.add(field);
    }

    public JPanel getPanel() { return panel; }
    public String getItemName() { return txtName.getText().trim(); }
    public String getCategory() { return (String) cbCategory.getSelectedItem(); }
    public String getItemLocation() { return txtLocation.getText().trim(); }
    public String getDate() { return txtDate.getText().trim(); }
    public String getDescription() { return txtDescription.getText().trim(); }

    public boolean isComplete() {
        return !getItemName().isEmpty()
                && !getItemLocation().isEmpty()
                && !getDate().isEmpty()
                && !getDate().equals("dd/MM/yyyy")
                && !getDescription().isEmpty();
    }

    public void clear() {
        txtName.setText("");
        cbCategory.setSelectedIndex(0);
        txtLocation.setText("");
        txtDate.setText("dd/MM/yyyy");
        txtDescription.setText("");
    }
}