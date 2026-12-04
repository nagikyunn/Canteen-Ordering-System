package canteen_project.view;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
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
        setSize(920, 575);
        setMinimumSize(new Dimension(850, 530));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout(0, 14));

        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(14, 20, 14, 20));

        JPanel brandRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        brandRow.setOpaque(false);

        JLabel bannerIcon = new JLabel(createVectorIcon("CANTEEN", 36, Color.WHITE));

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

        brandRow.add(bannerIcon);
        brandRow.add(titleStack);

        bannerPanel.add(brandRow, BorderLayout.WEST);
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

        JLabel menuSectionLabel = new JLabel("Available Menu Items", createVectorIcon("MENU", 16, PRIMARY_NAVY), SwingConstants.LEFT);
        menuSectionLabel.setIconTextGap(8);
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
        menuTable.getColumnModel().getColumn(2).setPreferredWidth(85);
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
        styleButton(addToOrderBtn, BTN_BLUE, Color.WHITE, createVectorIcon("PLUS", 15, Color.WHITE));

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

        JLabel cartSectionLabel = new JLabel("Current Order Summary", createVectorIcon("BAG", 16, PRIMARY_NAVY), SwingConstants.LEFT);
        cartSectionLabel.setIconTextGap(8);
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
        styleButton(removeItemBtn, BTN_RED, Color.WHITE, createVectorIcon("TRASH", 15, Color.WHITE));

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
        styleButton(backBtn, BTN_SLATE, Color.WHITE, createVectorIcon("BACK", 15, Color.WHITE));
        leftBottom.add(backBtn);

        JPanel rightBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBottom.setOpaque(false);
        viewStatusBtn = new JButton("Check Order Status");
        placeOrderBtn = new JButton("Place Order");
        styleButton(viewStatusBtn, BTN_AMBER, Color.WHITE, createVectorIcon("CLOCK", 15, Color.WHITE));
        styleButton(placeOrderBtn, BTN_GREEN, Color.WHITE, createVectorIcon("CHECK", 15, Color.WHITE));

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

    private void styleButton(JButton button, Color bgColor, Color fgColor, Icon icon) {
        Color hoverColor = bgColor.darker();
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setIcon(icon);
        button.setIconTextGap(7);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 14, 8, 14));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
    }

    private void styleTable(JTable table, boolean isMenuTable) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(32);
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
            private boolean drawCategoryPill = false;

            @Override
            public Component getTableCellRendererComponent(
                JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column
                );
                cell.setBorder(new EmptyBorder(0, 10, 0, 10));
                drawCategoryPill = false;

                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                }

                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setForeground(TEXT_DARK);

                if (isMenuTable) {
                    if (column == 0) {
                        cell.setHorizontalAlignment(SwingConstants.CENTER);
                    } else if (column == 2) {
                        cell.setHorizontalAlignment(SwingConstants.CENTER);
                        cell.setFont(new Font("Segoe UI", Font.BOLD, 11));
                        cell.setForeground(new Color(51, 65, 85));
                        drawCategoryPill = true;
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

            @Override
            protected void paintComponent(Graphics g) {
                if (drawCategoryPill) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRect(0, 0, getWidth(), getHeight());
                    int pillW = Math.min(getWidth() - 14, 70);
                    int pillH = 20;
                    int px = (getWidth() - pillW) / 2;
                    int py = (getHeight() - pillH) / 2;
                    g2.setColor(new Color(226, 232, 240));
                    g2.fillRoundRect(px, py, pillW, pillH, 10, 10);
                    g2.dispose();
                    setOpaque(false);
                    super.paintComponent(g);
                    setOpaque(true);
                } else {
                    super.paintComponent(g);
                }
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    private Icon createVectorIcon(String type, int size, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                if ("CANTEEN".equals(type)) {
                    g2.setColor(new Color(255, 255, 255, 36));
                    g2.fillRoundRect(0, 0, size, size, 12, 12);
                    g2.setColor(color);
                    g2.fillOval(size / 2 - 2, 7, 4, 4);
                    g2.drawArc(7, 10, size - 14, size - 12, 0, 180);
                    g2.drawLine(6, size - 10, size - 6, size - 10);
                } else if ("MENU".equals(type)) {
                    g2.drawRoundRect(2, 2, 5, 5, 1, 1);
                    g2.drawRoundRect(9, 2, 5, 5, 1, 1);
                    g2.drawRoundRect(2, 9, 5, 5, 1, 1);
                    g2.drawRoundRect(9, 9, 5, 5, 1, 1);
                } else if ("BAG".equals(type)) {
                    g2.drawRoundRect(3, 5, 10, 9, 2, 2);
                    g2.drawArc(5, 2, 6, 5, 0, 180);
                } else if ("PLUS".equals(type)) {
                    g2.drawLine(8, 3, 8, 12);
                    g2.drawLine(3, 8, 12, 8);
                } else if ("TRASH".equals(type)) {
                    g2.drawLine(3, 4, 12, 4);
                    g2.drawLine(6, 2, 9, 2);
                    g2.drawRoundRect(4, 4, 7, 9, 1, 1);
                    g2.drawLine(6, 7, 6, 10);
                    g2.drawLine(9, 7, 9, 10);
                } else if ("BACK".equals(type)) {
                    g2.drawLine(12, 8, 4, 8);
                    g2.drawLine(7, 4, 3, 8);
                    g2.drawLine(7, 12, 3, 8);
                } else if ("CLOCK".equals(type)) {
                    g2.drawOval(2, 2, 11, 11);
                    g2.drawLine(7, 5, 7, 8);
                    g2.drawLine(7, 8, 10, 9);
                } else if ("CHECK".equals(type)) {
                    g2.drawLine(3, 8, 6, 11);
                    g2.drawLine(6, 11, 13, 4);
                }

                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return size;
            }

            @Override
            public int getIconHeight() {
                return size;
            }
        };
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