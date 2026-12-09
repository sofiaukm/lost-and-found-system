package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Claim;
import model.Item;
import manager.ItemManager;
import manager.UserManager;

public class ManageItemsFrame {
    private JFrame frame;
    private String selectedStatus = "All";
    private DefaultTableModel tableModel;
    private JTable tblItems;

    public ManageItemsFrame() {
        frame = UIStyle.createFrame("Manage Items (Admin)", 1000, 580);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel filterBar = UIStyle.createContentPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        ButtonGroup group = new ButtonGroup();
        String[] statuses = {"All", Item.LOST, Item.FOUND, Item.CLAIM_PENDING, Item.RETURNED};
        for (String status : statuses) {
            JToggleButton chip = UIStyle.createChip(status);
            chip.setSelected(status.equals("All"));
            chip.addActionListener(e -> {
                selectedStatus = status;
                loadTable();
            });
            group.add(chip);
            filterBar.add(chip);
        }

        JPanel top = new JPanel(new BorderLayout());
        top.add(UIStyle.createHeader("Manage Items"), BorderLayout.NORTH);
        top.add(filterBar, BorderLayout.SOUTH);
        frame.add(top, BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Category", "Location", "Date", "Status", "Type", "Reported By", "Claim Proof"};
        tableModel = new DefaultTableModel(columns, 0);
        tblItems = new JTable(tableModel);
        tblItems.setDefaultEditor(Object.class, null);
        UIStyle.styleTable(tblItems);
        tblItems.getColumnModel().getColumn(0).setMaxWidth(60);
        frame.add(UIStyle.createTableCard(tblItems), BorderLayout.CENTER);

        JPanel buttons = UIStyle.createButtonBar();
        JButton btnLogout = UIStyle.createOutlineButton("Logout", UIStyle.NEUTRAL);
        JButton btnRefresh = UIStyle.createOutlineButton("Refresh", UIStyle.PRIMARY);
        JButton btnDelete = UIStyle.createButton("Delete", UIStyle.DANGER);
        JButton btnReject = UIStyle.createButton("Reject", UIStyle.WARNING);
        JButton btnApprove = UIStyle.createButton("Approve", UIStyle.SUCCESS);
        buttons.add(btnLogout);
        buttons.add(btnRefresh);
        buttons.add(btnDelete);
        buttons.add(btnReject);
        buttons.add(btnApprove);
        frame.add(buttons, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadTable());
        btnApprove.addActionListener(e -> approveClaim());
        btnReject.addActionListener(e -> rejectClaim());
        btnDelete.addActionListener(e -> deleteItem());
        btnLogout.addActionListener(e -> {
            UserManager.logout();
            frame.dispose();
            new LoginFrame();
        });

        loadTable();
        frame.setVisible(true);
    }

    private void loadTable() {
        tableModel.setRowCount(0);

        for (Item item : ItemManager.getAllItems()) {
            if (selectedStatus.equals("All") || item.getStatus().equals(selectedStatus)) {
                Claim claim = ItemManager.getClaimFor(item);
                String proof = "-";
                if (claim != null) {
                    proof = claim.getClaimant().getUsername() + ": " + claim.getProof();
                }
                tableModel.addRow(new Object[] {
                    item.getId(), item.getName(), item.getCategory(), item.getLocation(),
                    item.getDate(), item.getStatus(), item.getType(), item.getReportedBy(), proof
                });
            }
        }
    }

    private Item getSelectedItem() {
        int row = tblItems.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Please select an item first.");
            return null;
        }
        int id = (Integer) tableModel.getValueAt(row, 0);
        return ItemManager.findById(id);
    }

    private void approveClaim() {
        Item item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.getStatus().equals(Item.CLAIM_PENDING)) {
            JOptionPane.showMessageDialog(frame, "Only items with status Claim Pending can be approved.");
            return;
        }

        Claim claim = ItemManager.getClaimFor(item);
        int choice = JOptionPane.showConfirmDialog(frame,
                "Item: " + item.getName()
                + "\nClaimant: " + claim.getClaimant().getUsername()
                + "\nProof: " + claim.getProof()
                + "\n\nApprove this claim?",
                "Approve Claim", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            item.setStatus(Item.RETURNED);
            JOptionPane.showMessageDialog(frame, "Claim approved. Item marked as Returned.");
            loadTable();
        }
    }

    private void rejectClaim() {
        Item item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.getStatus().equals(Item.CLAIM_PENDING)) {
            JOptionPane.showMessageDialog(frame, "Only items with status Claim Pending can be rejected.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(frame,
                "Reject the claim for " + item.getName() + "?",
                "Reject Claim", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            ItemManager.removeClaim(ItemManager.getClaimFor(item));
            item.setStatus(Item.FOUND);
            JOptionPane.showMessageDialog(frame, "Claim rejected. Item is available as Found again.");
            loadTable();
        }
    }

    private void deleteItem() {
        Item item = getSelectedItem();
        if (item == null) {
            return;
        }
        if (!item.getStatus().equals(Item.RETURNED)) {
            JOptionPane.showMessageDialog(frame, "Only Returned items can be deleted.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(frame,
                "Delete record #" + item.getId() + " (" + item.getName() + ")? This cannot be undone.",
                "Delete Record", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            Claim claim = ItemManager.getClaimFor(item);
            if (claim != null) {
                ItemManager.removeClaim(claim);
            }
            ItemManager.removeItem(item);
            JOptionPane.showMessageDialog(frame, "Record deleted.");
            loadTable();
        }
    }
}