package canteen_project.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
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

public class CustomerView extends JFrame {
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
    private static final Color BTN_GREEN = new Color(22, 163, 74);
    private static final Color BTN_RED = new Color(220, 38, 38);

    private DefaultTableModel menuModel;
    private JTable menuTable;
    private DefaultTableModel cartModel;
    private JTable cartTable;

    private JTextField quantityField;
    private JLabel totalLabel;

    private JButton addToOrderBtn;
    private JButton removeItemBtn;
    private JButton backBtn;
    private JButton viewStatusBtn;
    private JButton placeOrderBtn;

    public CustomerView() {
        setTitle("Customer Menu - Canteen Ordering System");
        setSize(900, 560);
        setMinimumSize(new Dimension(840, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout(0, 14));

        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(14, 20, 14, 20));

        JPanel titleStack = new JPanel();
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));
        titleStack.setOpaque(false);

        JLabel headerLabel = new JLabel("Canteen Menu & Ordering");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Canteen Ordering System  |  Customer Ordering Portal");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(SUBTITLE_LIGHT);

        titleStack.add(headerLabel);
        titleStack.add(Box.createVerticalStrut(3));
        titleStack.add(subtitleLabel);

        bannerPanel.add(titleStack, BorderLayout.WEST);
        add(bannerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        centerPanel.setBackground(BG_MAIN);
        centerPanel.setBorder(new EmptyBorder(0, 18, 0, 18));

        JPanel leftCard = new JPanel(new BorderLayout(0, 10));
        leftCard.setBackground(BG_CARD);
        leftCard.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel menuSectionLabel = new JLabel("Available Menu Items");
        menuSectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menuSectionLabel.setForeground(TEXT_DARK);
        leftCard.add(menuSectionLabel, BorderLayout.NORTH);

        String[] menuColumns = {"ID", "Menu Item", "Category", "Price (PHP)"};
        menuModel = new DefaultTableModel(menuColumns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuModel);
        styleTable(menuTable, true);
        menuTable.getColumnModel().getColumn(0).setPreferredWidth(42);
        menuTable.getColumnModel().getColumn(1).setPreferredWidth(185);
        menuTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        menuTable.getColumnModel().getColumn(3).setPreferredWidth(90);

        JScrollPane menuScroll = new JScrollPane(menuTable);
        menuScroll.setBorder(new LineBorder(BORDER_LIGHT, 1));
        menuScroll.getViewport().setBackground(BG_CARD);
        leftCard.add(menuScroll, BorderLayout.CENTER);

        JPanel addCartPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        addCartPanel.setBackground(ROW_ALT);
        addCartPanel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));

        quantityField = new JTextField("1", 4);
        styleTextField(quantityField);
        quantityField.setHorizontalAlignment(SwingConstants.CENTER);

        addToOrderBtn = new JButton("Add to Order");
        styleButton(addToOrderBtn, BTN_BLUE, Color.WHITE);

        addCartPanel.add(createFieldLabel("Quantity:"));
        addCartPanel.add(quantityField);
        addCartPanel.add(addToOrderBtn);
        leftCard.add(addCartPanel, BorderLayout.SOUTH);

        JPanel rightCard = new JPanel(new BorderLayout(0, 10));
        rightCard.setBackground(BG_CARD);
        rightCard.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel cartSectionLabel = new JLabel("Current Order Summary");
        cartSectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartSectionLabel.setForeground(TEXT_DARK);
        rightCard.add(cartSectionLabel, BorderLayout.NORTH);

        String[] cartColumns = {"Item", "Qty", "Subtotal (PHP)"};
        cartModel = new DefaultTableModel(cartColumns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartModel);
        styleTable(cartTable, false);
        cartTable.getColumnModel().getColumn(0).setPreferredWidth(195);
        cartTable.getColumnModel().getColumn(1).setPreferredWidth(50);
        cartTable.getColumnModel().getColumn(2).setPreferredWidth(105);

        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.setBorder(new LineBorder(BORDER_LIGHT, 1));
        cartScroll.getViewport().setBackground(BG_CARD);
        rightCard.add(cartScroll, BorderLayout.CENTER);

        JPanel cartControlPanel = new JPanel(new BorderLayout(8, 0));
        cartControlPanel.setBackground(ROW_ALT);
        cartControlPanel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));

        removeItemBtn = new JButton("Remove Selected");
        styleButton(removeItemBtn, BTN_RED, Color.WHITE);

        totalLabel = new JLabel("Total Price: PHP 0.00", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalLabel.setForeground(PRIMARY_NAVY);

        cartControlPanel.add(removeItemBtn, BorderLayout.WEST);
        cartControlPanel.add(totalLabel, BorderLayout.EAST);
        rightCard.add(cartControlPanel, BorderLayout.SOUTH);

        centerPanel.add(leftCard);
        centerPanel.add(rightCard);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBackground(BG_CARD);
        bottomBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_LIGHT),
            new EmptyBorder(10, 18, 10, 18)
        ));

        JPanel leftBottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftBottom.setOpaque(false);
        backBtn = new JButton("Back to Login");
        styleButton(backBtn, BTN_SLATE, Color.WHITE);
        leftBottom.add(backBtn);

        JPanel rightBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBottom.setOpaque(false);
        viewStatusBtn = new JButton("Check Order Status");
        placeOrderBtn = new JButton("Place Order");
        styleButton(viewStatusBtn, BTN_AMBER, Color.WHITE);
        styleButton(placeOrderBtn, BTN_GREEN, Color.WHITE);

        rightBottom.add(viewStatusBtn);
        rightBottom.add(placeOrderBtn);

        bottomBar.add(leftBottom, BorderLayout.WEST);
        bottomBar.add(rightBottom, BorderLayout.EAST);
        add(bottomBar, BorderLayout.SOUTH);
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

    private void styleTable(JTable table, boolean isMenuTable) {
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

                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setForeground(TEXT_DARK);

                if (isMenuTable) {
                    if (column == 0 || column == 2) {
                        cell.setHorizontalAlignment(SwingConstants.CENTER);
                    } else if (column == 3) {
                        cell.setHorizontalAlignment(SwingConstants.RIGHT);
                    } else {
                        cell.setHorizontalAlignment(SwingConstants.LEFT);
                    }
                } else {
                    if (column == 1) {
                        cell.setHorizontalAlignment(SwingConstants.CENTER);
                    } else if (column == 2) {
                        cell.setHorizontalAlignment(SwingConstants.RIGHT);
                    } else {
                        cell.setHorizontalAlignment(SwingConstants.LEFT);
                    }
                }

                return cell;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    public DefaultTableModel getMenuModel() {
        return menuModel;
    }

    public JTable getMenuTable() {
        return menuTable;
    }

    public DefaultTableModel getCartModel() {
        return cartModel;
    }

    public JTable getCartTable() {
        return cartTable;
    }

    public JTextField getQuantityField() {
        return quantityField;
    }

    public void setTotalText(String text) {
        totalLabel.setText(text);
    }

    public JButton getAddToOrderButton() {
        return addToOrderBtn;
    }

    public JButton getRemoveItemButton() {
        return removeItemBtn;
    }

    public JButton getBackButton() {
        return backBtn;
    }

    public JButton getViewStatusButton() {
        return viewStatusBtn;
    }

    public JButton getPlaceOrderButton() {
        return placeOrderBtn;
    }
}