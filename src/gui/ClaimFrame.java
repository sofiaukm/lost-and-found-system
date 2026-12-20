package gui;
 
import javax.swing.*;
import java.awt.*;
import model.Claim;
import model.Item;
import manager.ItemManager;
import manager.UserManager;
 
public class ClaimFrame {
    private JFrame frame;
    private JComboBox<Item> cbItems;
    private JLabel lblName, lblInfo, lblDesc;
    private JPanel pillHolder;
    private JTextArea txtProof;
 
    public ClaimFrame() {
        frame = UIStyle.createFrame("Claim Item", 420, 720);
        frame.add(UIStyle.createHeader("Claim Item"), BorderLayout.NORTH);
 
        cbItems = UIStyle.styleCombo(new JComboBox<>());
        for (Item item : ItemManager.getItemsByStatus(Item.FOUND)) {
            cbItems.addItem(item);
        }
        JPanel selectPanel = new JPanel(new BorderLayout(0, 6));
        selectPanel.setOpaque(false);
        selectPanel.add(UIStyle.createLabel("Select a found item:"), BorderLayout.NORTH);
        selectPanel.add(cbItems, BorderLayout.CENTER);
 
        RoundedPanel detail = new RoundedPanel(new BorderLayout(0, 10), Color.WHITE, 26);
        detail.setBorder(BorderFactory.createEmptyBorder(0, 0, 18, 0));
        RoundedPanel banner = new RoundedPanel(new GridBagLayout(), UIStyle.PRIMARY, 26);
        banner.setPreferredSize(new Dimension(100, 110));
        JLabel lblBanner = new JLabel("FOUND");
        lblBanner.setFont(UIStyle.TITLE_FONT);
        lblBanner.setForeground(Color.WHITE);
        banner.add(lblBanner);
 
        lblName = new JLabel();
        lblName.setFont(UIStyle.TITLE_FONT);
        lblName.setForeground(UIStyle.TEXT);
        lblInfo = UIStyle.createMutedLabel("");
        lblDesc = new JLabel();
        lblDesc.setFont(UIStyle.LABEL_FONT);
        lblDesc.setForeground(UIStyle.TEXT);
        pillHolder = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pillHolder.setOpaque(false);
 
        JPanel text = new JPanel(new GridLayout(4, 1, 0, 4));
        text.setOpaque(false);
        text.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 18));
        text.add(lblName);
        text.add(lblInfo);
        text.add(lblDesc);
        text.add(pillHolder);
        detail.add(banner, BorderLayout.NORTH);
        detail.add(text, BorderLayout.CENTER);
 
        RoundedPanel proofCard = UIStyle.createCard(new BorderLayout(0, 6));
        txtProof = UIStyle.createTextArea(3);
        proofCard.add(UIStyle.createLabel("Proof of ownership (colour, contents, name, etc.):"), BorderLayout.NORTH);
        proofCard.add(txtProof, BorderLayout.CENTER);
 
        JPanel stack = new JPanel(new BorderLayout(0, 12));
        stack.setOpaque(false);
        stack.add(selectPanel, BorderLayout.NORTH);
        stack.add(detail, BorderLayout.CENTER);
        stack.add(proofCard, BorderLayout.SOUTH);
 
        JPanel content = UIStyle.createContentPanel(new BorderLayout());
        content.add(stack, BorderLayout.NORTH);
        frame.add(content, BorderLayout.CENTER);
 
        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        buttons.setBackground(UIStyle.BACKGROUND);
        buttons.setBorder(BorderFactory.createEmptyBorder(4, 22, 22, 22));
        JButton btnBack = UIStyle.createOutlineButton("Back", UIStyle.PRIMARY_DARK);
        JButton btnSubmit = UIStyle.createButton("This is mine", UIStyle.PRIMARY_DARK);
        buttons.add(btnBack);
        buttons.add(btnSubmit);
        frame.add(buttons, BorderLayout.SOUTH);
 
        cbItems.addActionListener(e -> showDetail());
        btnBack.addActionListener(e -> frame.dispose());
        btnSubmit.addActionListener(e -> submitClaim());
 
        showDetail();
        frame.setVisible(true);
 
        if (cbItems.getItemCount() == 0) {
            btnSubmit.setEnabled(false);
            JOptionPane.showMessageDialog(frame, "There are no found items to claim right now.");
        }
    }
 
    private void showDetail() {
        pillHolder.removeAll();
        if (cbItems.getItemCount() == 0) {
            lblName.setText("No found items yet");
            lblInfo.setText("");
            lblDesc.setText("");
        } else {
            Item item = cbItems.getItemAt(cbItems.getSelectedIndex());
            lblName.setText(item.getName());
            lblInfo.setText(item.getCategory() + "  |  " + item.getLocation() + "  |  " + item.getDate());
            lblDesc.setText(item.getDescription());
            pillHolder.add(UIStyle.createStatusPill(item.getStatus()));
        }
        pillHolder.revalidate();
        pillHolder.repaint();
    }
 
    private void submitClaim() {
        Item item = cbItems.getItemAt(cbItems.getSelectedIndex());
        String proof = txtProof.getText().trim();
 
        if (proof.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please describe your proof of ownership.",
                    "Proof Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        Claim claim = new Claim(UserManager.getCurrentUser(), item, proof);
        ItemManager.addClaim(claim);
        item.setStatus(Item.CLAIM_PENDING);
 
        JOptionPane.showMessageDialog(frame, "Claim submitted. Please wait for admin approval.");
        frame.dispose();
    }
}
