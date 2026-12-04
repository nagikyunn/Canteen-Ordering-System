package canteen_project.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class AdminView extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Color BG_MAIN = new Color(241, 245, 249);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color PRIMARY_NAVY = new Color(30, 58, 138);
    private static final Color SUBTITLE_LIGHT = new Color(219, 234, 254);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(71, 85, 105);
    private static final Color BORDER_LIGHT = new Color(203, 213, 225);
    private static final Color ROW_ALT = new Color(248, 250, 252);
    private static final Color ROW_SELECT = new Color(219, 234, 254);

    private static final Color BTN_SLATE = new Color(100, 116, 139);
    private static final Color BTN_BLUE = new Color(37, 99, 235);
    private static final Color BTN_AMBER = new Color(217, 119, 6);
    private static final Color BTN_TEAL = new Color(13, 148, 136);
    private static final Color BTN_GREEN = new Color(22, 163, 74);
    private static final Color BTN_RED = new Color(220, 38, 38);
    private static final Color TAB_INACTIVE_BG = new Color(226, 232, 240);

    private JLabel headerLabel;
    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JButton viewOrdersBtn;
    private JButton manageMenuBtn;
    private JButton logoutBtn;

    private DefaultTableModel ordersModel;
    private JTable ordersTable;
    private JButton refreshBtn;
    private JButton pendingBtn;
    private JButton preparingBtn;
    private JButton readyBtn;
    private JButton completedBtn;

    private DefaultTableModel menuModel;
    private JTable menuTable;
    private JTextField nameField;
    private JComboBox<String> categoryBox;
    private JTextField priceField;
    private JButton addBtn;
    private JButton toggleBtn;
    private JButton deleteBtn;

    public AdminView() {
        setTitle("Admin Dashboard - Canteen Ordering System");
        setSize(900, 580);
        setMinimumSize(new Dimension(840, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout(0, 12));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(BG_CARD);
        topPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));

        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(14, 20, 14, 20));
        bannerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel titleStack = new JPanel();
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));
        titleStack.setOpaque(false);

        headerLabel = new JLabel("Admin Dashboard - View Orders");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Canteen Ordering System  |  Staff Management Console");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(SUBTITLE_LIGHT);

        titleStack.add(headerLabel);
        titleStack.add(Box.createVerticalStrut(3));
        titleStack.add(subtitleLabel);

        logoutBtn = new JButton("Logout");
        styleButton(logoutBtn, BTN_RED, Color.WHITE);

        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 2));
        logoutWrap.setOpaque(false);
        logoutWrap.add(logoutBtn);

        bannerPanel.add(titleStack, BorderLayout.WEST);
        bannerPanel.add(logoutWrap, BorderLayout.EAST);
        topPanel.add(bannerPanel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        navPanel.setBackground(BG_CARD);
        navPanel.setBorder(new EmptyBorder(2, 16, 2, 16));
        navPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        viewOrdersBtn = new JButton("View Orders");
        manageMenuBtn = new JButton("Manage Menu Items");

        navPanel.add(viewOrdersBtn);
        navPanel.add(manageMenuBtn);
        topPanel.add(navPanel);

        add(topPanel, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG_MAIN);
        contentPanel.setBorder(new EmptyBorder(0, 18, 18, 18));

        contentPanel.add(createOrdersPanel(), "ORDERS");
        contentPanel.add(createMenuPanel(), "MENU");

        add(contentPanel, BorderLayout.CENTER);
        updateNavStyles("ORDERS");
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));

        String[] columns = {"Order ID", "Menu Item", "Quantity", "Total Price (PHP)", "Order Status"};
        ordersModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ordersTable = new JTable(ordersModel);
        styleTable(ordersTable, true);
        ordersTable.getColumnModel().getColumn(0).setPreferredWidth(90);
        ordersTable.getColumnModel().getColumn(1).setPreferredWidth(280);
        ordersTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        ordersTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        ordersTable.getColumnModel().getColumn(4).setPreferredWidth(115);

        JScrollPane scrollPane = new JScrollPane(ordersTable);
        scrollPane.setBorder(new LineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(BG_CARD);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(BG_CARD);
        statusBar.setBorder(new EmptyBorder(4, 0, 0, 0));

        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftActions.setOpaque(false);
        refreshBtn = new JButton("Refresh");
        styleButton(refreshBtn, BTN_BLUE, Color.WHITE);
        leftActions.add(refreshBtn);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightActions.setOpaque(false);
        pendingBtn = new JButton("Mark Pending");
        preparingBtn = new JButton("Mark Preparing");
        readyBtn = new JButton("Mark Ready");
        completedBtn = new JButton("Mark Completed");

        styleButton(pendingBtn, BTN_SLATE, Color.WHITE);
        styleButton(preparingBtn, BTN_AMBER, Color.WHITE);
        styleButton(readyBtn, BTN_TEAL, Color.WHITE);
        styleButton(completedBtn, BTN_GREEN, Color.WHITE);

        rightActions.add(pendingBtn);
        rightActions.add(preparingBtn);
        rightActions.add(readyBtn);
        rightActions.add(completedBtn);

        statusBar.add(leftActions, BorderLayout.WEST);
        statusBar.add(rightActions, BorderLayout.EAST);
        panel.add(statusBar, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));

        String[] columns = {"ID", "Menu Item", "Category", "Price (PHP)", "Available"};
        menuModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        menuTable = new JTable(menuModel);
        styleTable(menuTable, false);
        menuTable.getColumnModel().getColumn(0).setPreferredWidth(55);
        menuTable.getColumnModel().getColumn(1).setPreferredWidth(260);
        menuTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        menuTable.getColumnModel().getColumn(3).setPreferredWidth(105);
        menuTable.getColumnModel().getColumn(4).setPreferredWidth(90);

        JScrollPane scrollPane = new JScrollPane(menuTable);
        scrollPane.setBorder(new LineBorder(BORDER_LIGHT, 1));
        scrollPane.getViewport().setBackground(BG_CARD);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomControls = new JPanel(new BorderLayout(0, 8));
        bottomControls.setBackground(ROW_ALT);
        bottomControls.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(10, 12, 10, 12)
        ));

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        addPanel.setOpaque(false);

        nameField = new JTextField(18);
        styleTextField(nameField);

        categoryBox = new JComboBox<>(new String[]{"Meals", "Snacks", "Drinks"});
        categoryBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        categoryBox.setBackground(Color.WHITE);
        categoryBox.setForeground(TEXT_DARK);

        priceField = new JTextField(8);
        styleTextField(priceField);

        addBtn = new JButton("Add Item");
        styleButton(addBtn, BTN_GREEN, Color.WHITE);

        addPanel.add(createFieldLabel("Name:"));
        addPanel.add(nameField);
        addPanel.add(createFieldLabel("Category:"));
        addPanel.add(categoryBox);
        addPanel.add(createFieldLabel("Price:"));
        addPanel.add(priceField);
        addPanel.add(addBtn);

        JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        editPanel.setOpaque(false);
        editPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_LIGHT),
            new EmptyBorder(8, 0, 0, 0)
        ));

        toggleBtn = new JButton("Toggle Availability");
        deleteBtn = new JButton("Delete Selected");

        styleButton(toggleBtn, BTN_AMBER, Color.WHITE);
        styleButton(deleteBtn, BTN_RED, Color.WHITE);

        editPanel.add(toggleBtn);
        editPanel.add(deleteBtn);

        bottomControls.add(addPanel, BorderLayout.NORTH);
        bottomControls.add(editPanel, BorderLayout.SOUTH);
        panel.add(bottomControls, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_MUTED);
        return label;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT_DARK);
        field.setBackground(Color.WHITE);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(5, 8, 5, 8)
        ));
    }

    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 14, 8, 14));
    }

    private void styleTable(JTable table, boolean isOrdersTable) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(30);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(ROW_SELECT);
        table.setSelectionForeground(TEXT_DARK);

        JTableHeader header = table.getTableHeader();
        header.setBackground(PRIMARY_NAVY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 34));
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getTableCellRendererComponent(
                JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column
                );
                cell.setBorder(new EmptyBorder(0, 10, 0, 10));

                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                }

                String text = value == null ? "" : value.toString();
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setForeground(TEXT_DARK);

                if (column == 0 || column == 2 || column == 4) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 3) {
                    cell.setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    cell.setHorizontalAlignment(SwingConstants.LEFT);
                }

                if (column == 4) {
                    cell.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    if (isOrdersTable) {
                        if ("Pending".equalsIgnoreCase(text)) {
                            cell.setForeground(new Color(180, 83, 9));
                        } else if ("Preparing".equalsIgnoreCase(text)) {
                            cell.setForeground(new Color(29, 78, 216));
                        } else if ("Ready".equalsIgnoreCase(text)) {
                            cell.setForeground(new Color(15, 118, 110));
                        } else if ("Completed".equalsIgnoreCase(text)) {
                            cell.setForeground(new Color(21, 128, 61));
                        }
                    } else {
                        if ("Yes".equalsIgnoreCase(text) || "Available".equalsIgnoreCase(text)) {
                            cell.setForeground(new Color(21, 128, 61));
                        } else {
                            cell.setForeground(new Color(185, 28, 28));
                        }
                    }
                }

                return cell;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    private void updateNavStyles(String activeCard) {
        if ("ORDERS".equals(activeCard)) {
            styleButton(viewOrdersBtn, PRIMARY_NAVY, Color.WHITE);
            styleButton(manageMenuBtn, TAB_INACTIVE_BG, TEXT_DARK);
        } else {
            styleButton(viewOrdersBtn, TAB_INACTIVE_BG, TEXT_DARK);
            styleButton(manageMenuBtn, PRIMARY_NAVY, Color.WHITE);
        }
    }

    public void showCard(String cardName) {
        cardLayout.show(contentPanel, cardName);
        updateNavStyles(cardName);
        if ("ORDERS".equals(cardName)) {
            headerLabel.setText("Admin Dashboard - View Orders");
        } else if ("MENU".equals(cardName)) {
            headerLabel.setText("Admin Dashboard - Manage Menu Items");
        }
    }

    public JButton getViewOrdersButton() {
        return viewOrdersBtn;
    }

    public JButton getManageMenuButton() {
        return manageMenuBtn;
    }

    public JButton getLogoutButton() {
        return logoutBtn;
    }

    public DefaultTableModel getOrdersModel() {
        return ordersModel;
    }

    public JTable getOrdersTable() {
        return ordersTable;
    }

    public JButton getRefreshButton() {
        return refreshBtn;
    }

    public JButton getPendingButton() {
        return pendingBtn;
    }

    public JButton getPreparingButton() {
        return preparingBtn;
    }

    public JButton getReadyButton() {
        return readyBtn;
    }

    public JButton getCompletedButton() {
        return completedBtn;
    }

    public DefaultTableModel getMenuModel() {
        return menuModel;
    }

    public JTable getMenuTable() {
        return menuTable;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JComboBox<String> getCategoryBox() {
        return categoryBox;
    }

    public JTextField getPriceField() {
        return priceField;
    }

    public JButton getAddButton() {
        return addBtn;
    }

    public JButton getToggleButton() {
        return toggleBtn;
    }

    public JButton getDeleteButton() {
        return deleteBtn;
    }
}