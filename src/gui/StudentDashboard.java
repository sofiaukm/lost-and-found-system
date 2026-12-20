package gui;
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import model.Item;
import model.User;
import manager.ItemManager;
import manager.UserManager;
 
public class StudentDashboard {
    private JFrame frame;
    private JPanel latestList;
 
    public StudentDashboard(User user) {
        frame = UIStyle.createFrame("Student Dashboard", 420, 760);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        RoundedPanel header = new RoundedPanel(new BorderLayout(0, 12), UIStyle.PRIMARY, 40);
        header.setBorder(BorderFactory.createEmptyBorder(22, 22, 20, 22));
        JLabel lblLogo = UIStyle.createLogo(Color.WHITE);
        lblLogo.setFont(UIStyle.LOGO_FONT.deriveFont(26f));
        JLabel lblWelcome = new JLabel("Welcome, " + user.getUsername());
        lblWelcome.setFont(UIStyle.LABEL_FONT);
        lblWelcome.setForeground(Color.WHITE);
        JPanel titleRow = new JPanel(new BorderLayout());
        titleRow.setOpaque(false);
        titleRow.add(lblLogo, BorderLayout.NORTH);
        titleRow.add(lblWelcome, BorderLayout.SOUTH);
 
        RoundedPanel searchBar = new RoundedPanel(new BorderLayout(), Color.WHITE, 22);
        searchBar.setBorder(BorderFactory.createEmptyBorder(9, 14, 9, 14));
        searchBar.add(UIStyle.createMutedLabel("View & Search items..."), BorderLayout.CENTER);
        searchBar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new ViewSearchFrame();
            }
        });
        header.add(titleRow, BorderLayout.NORTH);
        header.add(searchBar, BorderLayout.SOUTH);
 
        JPanel headerWrap = new JPanel(new BorderLayout());
        headerWrap.setBackground(UIStyle.BACKGROUND);
        headerWrap.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        headerWrap.add(header);
        frame.add(headerWrap, BorderLayout.NORTH);
 
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(UIStyle.BACKGROUND);
        body.setBorder(BorderFactory.createEmptyBorder(16, 18, 10, 18));
 
        JPanel bigCards = new JPanel(new GridLayout(1, 2, 12, 0));
        bigCards.setOpaque(false);
        bigCards.add(createActionCard("Lost", "Report a lost item", UIStyle.PRIMARY, () -> new ReportLostFrame()));
        bigCards.add(createActionCard("Found", "Report a found item", UIStyle.ACCENT, () -> new ReportFoundFrame()));
        bigCards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        bigCards.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(bigCards);
        body.add(Box.createVerticalStrut(18));
 
        JLabel lblLatest = new JLabel("Latest items");
        lblLatest.setFont(UIStyle.SUBTITLE_FONT);
        lblLatest.setForeground(UIStyle.TEXT);
        lblLatest.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(lblLatest);
        body.add(Box.createVerticalStrut(10));
 
        latestList = new JPanel(new GridLayout(0, 1, 0, 8));
        latestList.setOpaque(false);
        latestList.setAlignmentX(Component.LEFT_ALIGNMENT);
        body.add(latestList);
        loadLatest();
        frame.add(body, BorderLayout.CENTER);
 
        RoundedPanel nav = new RoundedPanel(new GridLayout(1, 3, 8, 0), Color.WHITE, 30);
        nav.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JButton btnRefresh = UIStyle.createOutlineButton("Refresh", UIStyle.PRIMARY);
        JButton btnClaim = UIStyle.createButton("Claim Item", UIStyle.PRIMARY_DARK);
        JButton btnLogout = UIStyle.createOutlineButton("Logout", UIStyle.NEUTRAL);
        nav.add(btnRefresh);
        nav.add(btnClaim);
        nav.add(btnLogout);
        JPanel navWrap = new JPanel(new BorderLayout());
        navWrap.setBackground(UIStyle.BACKGROUND);
        navWrap.setBorder(BorderFactory.createEmptyBorder(6, 14, 14, 14));
        navWrap.add(nav);
        frame.add(navWrap, BorderLayout.SOUTH);
 
        btnRefresh.addActionListener(e -> loadLatest());
        btnClaim.addActionListener(e -> new ClaimFrame());
        btnLogout.addActionListener(e -> {
            UserManager.logout();
            frame.dispose();
            new LoginFrame();
        });
 
        frame.setVisible(true);
    }
 
    private RoundedPanel createActionCard(String title, String subtitle, Color color, Runnable action) {
        RoundedPanel card = new RoundedPanel(new BorderLayout(), color, 26);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
 
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(UIStyle.TITLE_FONT);
        lblTitle.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(UIStyle.SMALL_FONT);
        lblSub.setForeground(Color.WHITE);
        JPanel text = new JPanel(new GridLayout(2, 1));
        text.setOpaque(false);
        text.add(lblTitle);
        text.add(lblSub);
 
        JButton btnOpen = UIStyle.createOutlineButton("Open", color);
        btnOpen.addActionListener(e -> action.run());
        JPanel openWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        openWrap.setOpaque(false);
        openWrap.add(btnOpen);
 
        card.add(text, BorderLayout.NORTH);
        card.add(openWrap, BorderLayout.SOUTH);
        return card;
    }
 
    private void loadLatest() {
        latestList.removeAll();
        ArrayList<Item> items = ItemManager.getAllItems();
        int shown = 0;
        for (int i = items.size() - 1; i >= 0 && shown < 4; i--) {
            latestList.add(createItemRow(items.get(i)));
            shown++;
        }
        latestList.revalidate();
        latestList.repaint();
    }
 
    private RoundedPanel createItemRow(Item item) {
        RoundedPanel row = new RoundedPanel(new BorderLayout(12, 0), Color.WHITE, 22);
        row.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
 
        RoundedPanel icon = new RoundedPanel(new GridBagLayout(), UIStyle.SOFT, 16);
        icon.setPreferredSize(new Dimension(42, 42));
        JLabel lblInitial = new JLabel(item.getName().substring(0, 1));
        lblInitial.setFont(UIStyle.SUBTITLE_FONT);
        lblInitial.setForeground(UIStyle.PRIMARY_DARK);
        icon.add(lblInitial);
 
        JLabel lblName = new JLabel(item.getName());
        lblName.setFont(UIStyle.BUTTON_FONT);
        lblName.setForeground(UIStyle.TEXT);
        JPanel text = new JPanel(new GridLayout(2, 1));
        text.setOpaque(false);
        text.add(lblName);
        text.add(UIStyle.createMutedLabel(item.getType() + " at " + item.getLocation()));
 
        JPanel pillWrap = new JPanel(new GridBagLayout());
        pillWrap.setOpaque(false);
        pillWrap.add(UIStyle.createStatusPill(item.getStatus()));
 
        row.add(icon, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        row.add(pillWrap, BorderLayout.EAST);
        return row;
    }
}
