package gui;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import model.Item;
import manager.ItemManager;
import manager.ItemSearch;
 
public class ViewSearchFrame {
    private JFrame frame;
    private JTextField txtSearch;
    private JToggleButton chipAll;
    private String selectedCategory = "All";
    private DefaultTableModel tableModel;
    private JTable tblItems;
 
    public ViewSearchFrame() {
        frame = UIStyle.createFrame("View & Search Items", 820, 560);
 
        RoundedPanel searchBox = new RoundedPanel(new BorderLayout(8, 0), Color.WHITE, 24);
        searchBox.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 6));
        txtSearch = new JTextField();
        txtSearch.setFont(UIStyle.LABEL_FONT);
        txtSearch.setBorder(BorderFactory.createEmptyBorder());
        txtSearch.setOpaque(false);
        JButton btnSearch = UIStyle.createButton("Search", UIStyle.PRIMARY);
        searchBox.add(UIStyle.createMutedLabel("Keyword:"), BorderLayout.WEST);
        searchBox.add(txtSearch, BorderLayout.CENTER);
        searchBox.add(btnSearch, BorderLayout.EAST);
 
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        chips.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        chipAll = addChip("All", chips, group);
        chipAll.setSelected(true);
        for (String category : Item.CATEGORIES) {
            addChip(category, chips, group);
        }
 
        JPanel searchArea = UIStyle.createContentPanel(new BorderLayout(0, 12));
        searchArea.add(searchBox, BorderLayout.NORTH);
        searchArea.add(chips, BorderLayout.SOUTH);
 
        JPanel top = new JPanel(new BorderLayout());
        top.add(UIStyle.createHeader("View & Search Items"), BorderLayout.NORTH);
        top.add(searchArea, BorderLayout.SOUTH);
        frame.add(top, BorderLayout.NORTH);
 
        String[] columns = {"ID", "Name", "Category", "Location", "Date", "Status", "Type"};
        tableModel = new DefaultTableModel(columns, 0);
        tblItems = new JTable(tableModel);
        tblItems.setDefaultEditor(Object.class, null);
        UIStyle.styleTable(tblItems);
        tblItems.getColumnModel().getColumn(0).setMaxWidth(60);
        frame.add(UIStyle.createTableCard(tblItems), BorderLayout.CENTER);
 
        JPanel buttons = UIStyle.createButtonBar();
        JButton btnBack = UIStyle.createOutlineButton("Back", UIStyle.NEUTRAL);
        JButton btnShowAll = UIStyle.createOutlineButton("Show All", UIStyle.PRIMARY);
        buttons.add(btnBack);
        buttons.add(btnShowAll);
        frame.add(buttons, BorderLayout.SOUTH);
 
        btnSearch.addActionListener(e -> doSearch());
        txtSearch.addActionListener(e -> doSearch());
        btnShowAll.addActionListener(e -> showAll());
        btnBack.addActionListener(e -> frame.dispose());
 
        loadTable(ItemManager.getAllItems());
        frame.setVisible(true);
    }
 
    private JToggleButton addChip(String category, JPanel chips, ButtonGroup group) {
        JToggleButton chip = UIStyle.createChip(category);
        chip.addActionListener(e -> {
            selectedCategory = category;
            doSearch();
        });
        group.add(chip);
        chips.add(chip);
        return chip;
    }
 
    private void doSearch() {
        String keyword = txtSearch.getText();
        ArrayList<Item> results;
 
        if (selectedCategory.equals("All")) {
            results = ItemSearch.search(keyword);
        } else {
            results = ItemSearch.search(keyword, selectedCategory);
        }
 
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No items found.");
        }
        loadTable(results);
    }
 
    private void showAll() {
        txtSearch.setText("");
        selectedCategory = "All";
        chipAll.setSelected(true);
        loadTable(ItemManager.getAllItems());
    }
 
    private void loadTable(ArrayList<Item> list) {
        tableModel.setRowCount(0);
        for (Item item : list) {
            tableModel.addRow(new Object[] {
                item.getId(), item.getName(), item.getCategory(), item.getLocation(),
                item.getDate(), item.getStatus(), item.getType()
            });
        }
    }
}
