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
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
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

import canteen_project.model.MenuItem;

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
    private static final Color TAB_INACTIVE_BG = new Color(226, 232, 240);

    private static final Color BTN_GREEN = new Color(22, 163, 74);
    private static final Color BTN_RED = new Color(220, 38, 38);

    private DefaultTableModel menuModel;
    private JTable menuTable;
    private JPanel menuGridPanel;
    private JScrollPane menuScroll;
    private List<JPanel> cardPanels = new ArrayList<>();
    private int selectedMenuIndex = -1;
    private int currentColumns = 3;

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
        setSize(880, 550);
        setMinimumSize(new Dimension(820, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout(0, 10));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(BG_CARD);
        topPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));

        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(10, 16, 10, 16));
        bannerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel brandRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandRow.setOpaque(false);

        JLabel bannerIcon = new JLabel(createVectorIcon("CANTEEN", 30, Color.WHITE));

        JPanel titleStack = new JPanel();
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));
        titleStack.setOpaque(false);

        JLabel headerLabel = new JLabel("Canteen Menu & Ordering");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Canteen Ordering System  |  Customer Ordering Portal");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitleLabel.setForeground(SUBTITLE_LIGHT);

        titleStack.add(headerLabel);
        titleStack.add(Box.createVerticalStrut(2));
        titleStack.add(subtitleLabel);

        brandRow.add(bannerIcon);
        brandRow.add(titleStack);

        backBtn = new JButton("Logout");
        styleButton(backBtn, BTN_RED, Color.WHITE, createVectorIcon("LOGOUT", 14, Color.WHITE));

        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 1));
        logoutWrap.setOpaque(false);
        logoutWrap.add(backBtn);

        bannerPanel.add(brandRow, BorderLayout.WEST);
        bannerPanel.add(logoutWrap, BorderLayout.EAST);
        topPanel.add(bannerPanel);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 7));
        navPanel.setBackground(BG_CARD);
        navPanel.setBorder(new EmptyBorder(1, 14, 1, 14));
        navPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton viewMenuBadgeBtn = new JButton("View Menu");
        styleButton(viewMenuBadgeBtn, PRIMARY_NAVY, Color.WHITE, createVectorIcon("MENU", 14, Color.WHITE));

        viewStatusBtn = new JButton("Check Order Status");
        styleButton(viewStatusBtn, TAB_INACTIVE_BG, TEXT_DARK, createVectorIcon("CLOCK", 14, TEXT_DARK));

        navPanel.add(viewMenuBadgeBtn);
        navPanel.add(viewStatusBtn);
        topPanel.add(navPanel);

        add(topPanel, BorderLayout.NORTH);

        menuModel = new DefaultTableModel(new String[]{"ID", "Menu Item", "Category", "Price (PHP)"}, 0);
        menuTable = new JTable(menuModel);

        JPanel centerPanel = new JPanel(new BorderLayout(12, 0));
        centerPanel.setBackground(BG_MAIN);
        centerPanel.setBorder(new EmptyBorder(0, 14, 14, 14));

        JPanel leftCard = new JPanel(new BorderLayout(0, 8));
        leftCard.setBackground(BG_CARD);
        leftCard.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel menuSectionLabel = new JLabel("Available Menu Items", createVectorIcon("MENU", 15, PRIMARY_NAVY), SwingConstants.LEFT);
        menuSectionLabel.setIconTextGap(7);
        menuSectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menuSectionLabel.setForeground(TEXT_DARK);
        leftCard.add(menuSectionLabel, BorderLayout.NORTH);

        menuGridPanel = new JPanel(new GridLayout(0, currentColumns, 10, 10));
        menuGridPanel.setBackground(BG_CARD);
        menuGridPanel.setBorder(new EmptyBorder(4, 4, 4, 4));

        JPanel gridHolder = new JPanel(new BorderLayout());
        gridHolder.setBackground(BG_CARD);
        gridHolder.add(menuGridPanel, BorderLayout.NORTH);

        menuScroll = new JScrollPane(gridHolder);
        menuScroll.setBorder(new LineBorder(BORDER_LIGHT, 1));
        menuScroll.getViewport().setBackground(BG_CARD);
        menuScroll.getVerticalScrollBar().setUnitIncrement(16);
        menuScroll.getViewport().addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                adjustGridColumns();
            }
        });
        leftCard.add(menuScroll, BorderLayout.CENTER);

        JPanel addCartPanel = new JPanel(new BorderLayout(8, 0));
        addCartPanel.setBackground(ROW_ALT);
        addCartPanel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(6, 8, 6, 8)
        ));

        JPanel qtyGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        qtyGroup.setOpaque(false);
        quantityField = new JTextField("1", 4);
        styleTextField(quantityField);
        quantityField.setHorizontalAlignment(SwingConstants.CENTER);
        qtyGroup.add(createFieldLabel("Quantity:"));
        qtyGroup.add(quantityField);

        addToOrderBtn = new JButton("Add to Order");
        styleButton(addToOrderBtn, PRIMARY_NAVY, Color.WHITE, createVectorIcon("PLUS", 14, Color.WHITE));

        addCartPanel.add(qtyGroup, BorderLayout.WEST);
        addCartPanel.add(addToOrderBtn, BorderLayout.CENTER);
        leftCard.add(addCartPanel, BorderLayout.SOUTH);

        JPanel rightCard = new JPanel(new BorderLayout(0, 8));
        rightCard.setPreferredSize(new Dimension(305, 0));
        rightCard.setBackground(BG_CARD);
        rightCard.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(10, 10, 10, 10)
        ));

        JPanel cartHeader = new JPanel(new BorderLayout());
        cartHeader.setOpaque(false);
        JLabel cartSectionLabel = new JLabel("Current Order Summary", createVectorIcon("BAG", 15, PRIMARY_NAVY), SwingConstants.LEFT);
        cartSectionLabel.setIconTextGap(7);
        cartSectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartSectionLabel.setForeground(TEXT_DARK);

        removeItemBtn = new JButton("Remove");
        styleButton(removeItemBtn, BTN_RED, Color.WHITE, createVectorIcon("TRASH", 13, Color.WHITE));
        removeItemBtn.setBorder(new EmptyBorder(4, 9, 4, 9));

        cartHeader.add(cartSectionLabel, BorderLayout.WEST);
        cartHeader.add(removeItemBtn, BorderLayout.EAST);
        rightCard.add(cartHeader, BorderLayout.NORTH);

        String[] cartColumns = {"Item", "Qty", "Subtotal (PHP)"};
        cartModel = new DefaultTableModel(cartColumns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        cartTable = new JTable(cartModel);
        styleCartTable(cartTable);
        cartTable.getColumnModel().getColumn(0).setPreferredWidth(145);
        cartTable.getColumnModel().getColumn(1).setPreferredWidth(40);
        cartTable.getColumnModel().getColumn(2).setPreferredWidth(85);

        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.setBorder(new LineBorder(BORDER_LIGHT, 1));
        cartScroll.getViewport().setBackground(BG_CARD);
        rightCard.add(cartScroll, BorderLayout.CENTER);

        JPanel cartFooter = new JPanel();
        cartFooter.setLayout(new BoxLayout(cartFooter, BoxLayout.Y_AXIS));
        cartFooter.setBackground(BG_CARD);
        cartFooter.setBorder(new EmptyBorder(3, 0, 0, 0));

        totalLabel = new JLabel("Total Price: PHP 0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalLabel.setForeground(PRIMARY_NAVY);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        placeOrderBtn = new JButton("Place Order");
        styleButton(placeOrderBtn, BTN_GREEN, Color.WHITE, createVectorIcon("CHECK", 15, Color.WHITE));
        placeOrderBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        placeOrderBtn.setPreferredSize(new Dimension(285, 35));
        placeOrderBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        cartFooter.add(totalLabel);
        cartFooter.add(Box.createVerticalStrut(8));
        cartFooter.add(placeOrderBtn);
        rightCard.add(cartFooter, BorderLayout.SOUTH);

        centerPanel.add(leftCard, BorderLayout.CENTER);
        centerPanel.add(rightCard, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);
    }

    private void adjustGridColumns() {
        int viewportWidth = menuScroll.getViewport().getWidth();
        if (viewportWidth <= 0) {
            return;
        }
        int idealCols = Math.max(2, Math.min(5, viewportWidth / 195));
        if (idealCols != currentColumns) {
            currentColumns = idealCols;
            menuGridPanel.setLayout(new GridLayout(0, currentColumns, 10, 10));
            menuGridPanel.revalidate();
            menuGridPanel.repaint();
        }
    }

    public void setMenuCards(List<MenuItem> items) {
        menuGridPanel.removeAll();
        cardPanels.clear();
        selectedMenuIndex = -1;

        for (int i = 0; i < items.size(); i++) {
            final int index = i;
            MenuItem item = items.get(i);

            JPanel card = new JPanel(new BorderLayout(0, 6));
            card.setBackground(ROW_ALT);
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            card.setBorder(new CompoundBorder(
                new LineBorder(BORDER_LIGHT, 1, true),
                new EmptyBorder(7, 7, 7, 7)
            ));

            JLabel photoLabel = new JLabel("", SwingConstants.CENTER);
            photoLabel.setPreferredSize(new Dimension(150, 82));
            photoLabel.setOpaque(true);
            photoLabel.setBackground(Color.WHITE);
            photoLabel.setBorder(new LineBorder(new Color(226, 232, 240), 1, true));
            photoLabel.setIcon(loadMealImage(item.getImagePath(), item.getCategory(), 144, 76));

            JPanel infoPanel = new JPanel(new BorderLayout(0, 4));
            infoPanel.setOpaque(false);

            JLabel nameLabel = new JLabel("<html><body style='width:130px;'>" + item.getName() + "</body></html>");
            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            nameLabel.setForeground(TEXT_DARK);

            JPanel metaRow = new JPanel(new BorderLayout());
            metaRow.setOpaque(false);

            JLabel idLabel = new JLabel("ID " + item.getItemId());
            idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            idLabel.setForeground(TEXT_MUTED);

            JLabel priceLabel = new JLabel(String.format("%.2f PHP", item.getPrice()));
            priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            priceLabel.setForeground(PRIMARY_NAVY);

            metaRow.add(idLabel, BorderLayout.WEST);
            metaRow.add(priceLabel, BorderLayout.EAST);

            infoPanel.add(nameLabel, BorderLayout.NORTH);
            infoPanel.add(metaRow, BorderLayout.SOUTH);

            card.add(photoLabel, BorderLayout.NORTH);
            card.add(infoPanel, BorderLayout.CENTER);

            card.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    selectCard(index);
                }
            });

            cardPanels.add(card);
            menuGridPanel.add(card);
        }

        adjustGridColumns();
        menuGridPanel.revalidate();
        menuGridPanel.repaint();
    }

    public void selectCard(int index) {
        selectedMenuIndex = index;
        for (int i = 0; i < cardPanels.size(); i++) {
            JPanel card = cardPanels.get(i);
            if (i == index) {
                card.setBackground(ROW_SELECT);
                card.setBorder(new CompoundBorder(
                    new LineBorder(PRIMARY_NAVY, 2, true),
                    new EmptyBorder(6, 6, 6, 6)
                ));
            } else {
                card.setBackground(ROW_ALT);
                card.setBorder(new CompoundBorder(
                    new LineBorder(BORDER_LIGHT, 1, true),
                    new EmptyBorder(7, 7, 7, 7)
                ));
            }
        }
    }

    public int getSelectedMenuIndex() {
        return selectedMenuIndex;
    }

    private Icon loadMealImage(String path, String category, int maxWidth, int maxHeight) {
        if (path != null && !path.isBlank()) {
            File file = new File(path);
            if (file.exists()) {
                ImageIcon raw = new ImageIcon(path);
                int origW = raw.getIconWidth();
                int origH = raw.getIconHeight();
                if (origW > 0 && origH > 0) {
                    double scale = Math.min((double) maxWidth / origW, (double) maxHeight / origH);
                    int targetW = Math.max(1, (int) Math.round(origW * scale));
                    int targetH = Math.max(1, (int) Math.round(origH * scale));
                    Image scaled = raw.getImage().getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
                    return new ImageIcon(scaled);
                }
            }
        }
        return createMealIllustrationIcon(category, maxWidth, maxHeight);
    }

    private Icon createMealIllustrationIcon(String category, int width, int height) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);

                g2.setColor(new Color(248, 250, 252));
                g2.fillRect(0, 0, width, height);

                int cx = width / 2;
                int cy = height / 2 - 5;

                if ("Drinks".equalsIgnoreCase(category)) {
                    g2.setColor(new Color(186, 230, 253));
                    g2.fillRoundRect(cx - 10, cy - 16, 20, 34, 6, 6);
                    g2.setColor(new Color(2, 132, 199));
                    g2.setStroke(new BasicStroke(1.8f));
                    g2.drawRoundRect(cx - 10, cy - 16, 20, 34, 6, 6);
                    g2.fillRect(cx - 6, cy - 20, 12, 4);
                } else if ("Snacks".equalsIgnoreCase(category)) {
                    g2.setColor(new Color(254, 243, 199));
                    g2.fillArc(cx - 20, cy - 7, 40, 26, 180, 180);
                    g2.setColor(new Color(217, 119, 6));
                    g2.setStroke(new BasicStroke(1.8f));
                    g2.drawArc(cx - 20, cy - 7, 40, 26, 180, 180);
                    g2.drawArc(cx - 14, cy - 4, 28, 10, 0, 180);
                    g2.drawArc(cx - 10, cy - 8, 20, 8, 0, 180);
                } else {
                    g2.setColor(new Color(219, 234, 254));
                    g2.fillOval(cx - 24, cy - 15, 48, 30);
                    g2.setColor(PRIMARY_NAVY);
                    g2.setStroke(new BasicStroke(1.8f));
                    g2.drawOval(cx - 24, cy - 15, 48, 30);
                    g2.drawOval(cx - 16, cy - 9, 32, 18);
                }

                g2.setFont(new Font("Segoe UI", Font.BOLD, 9));
                g2.setColor(TEXT_MUTED);
                String label = "No Photo";
                int textW = g2.getFontMetrics().stringWidth(label);
                g2.drawString(label, (width - textW) / 2, height - 5);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return width;
            }

            @Override
            public int getIconHeight() {
                return height;
            }
        };
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_MUTED);
        return label;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        field.setForeground(TEXT_DARK);
        field.setBackground(Color.WHITE);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(4, 6, 4, 6)
        ));
    }

    private void styleButton(JButton button, Color bgColor, Color fgColor, Icon icon) {
        Color hoverColor = bgColor.darker();
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setIcon(icon);
        button.setIconTextGap(6);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(6, 12, 6, 12));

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

    private void styleCartTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(28);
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
        header.setFont(new Font("Segoe UI", Font.BOLD, 11));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 28));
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
                cell.setBorder(new EmptyBorder(0, 6, 0, 6));
                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                }
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                cell.setForeground(TEXT_DARK);

                if (column == 1) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 2) {
                    cell.setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    cell.setHorizontalAlignment(SwingConstants.LEFT);
                }
                return cell;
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
                    g2.fillRoundRect(0, 0, size, size, 10, 10);
                    g2.setColor(color);
                    g2.fillOval(size / 2 - 2, 6, 4, 4);
                    g2.drawArc(6, 9, size - 12, size - 10, 0, 180);
                    g2.drawLine(5, size - 8, size - 5, size - 8);
                } else if ("MENU".equals(type)) {
                    g2.drawRoundRect(2, 2, 4, 4, 1, 1);
                    g2.drawRoundRect(8, 2, 4, 4, 1, 1);
                    g2.drawRoundRect(2, 8, 4, 4, 1, 1);
                    g2.drawRoundRect(8, 8, 4, 4, 1, 1);
                } else if ("BAG".equals(type)) {
                    g2.drawRoundRect(3, 5, 9, 8, 2, 2);
                    g2.drawArc(5, 2, 5, 4, 0, 180);
                } else if ("PLUS".equals(type)) {
                    g2.drawLine(7, 3, 7, 11);
                    g2.drawLine(3, 7, 11, 7);
                } else if ("TRASH".equals(type)) {
                    g2.drawLine(3, 4, 11, 4);
                    g2.drawLine(5, 2, 9, 2);
                    g2.drawRoundRect(4, 4, 6, 8, 1, 1);
                    g2.drawLine(6, 6, 6, 10);
                    g2.drawLine(8, 6, 8, 10);
                } else if ("LOGOUT".equals(type)) {
                    g2.drawLine(5, 7, 12, 7);
                    g2.drawLine(9, 4, 12, 7);
                    g2.drawLine(9, 10, 12, 7);
                    g2.drawLine(6, 3, 2, 3);
                    g2.drawLine(2, 3, 2, 11);
                    g2.drawLine(6, 11, 2, 11);
                } else if ("CLOCK".equals(type)) {
                    g2.drawOval(2, 2, 10, 10);
                    g2.drawLine(7, 4, 7, 7);
                    g2.drawLine(7, 7, 9, 8);
                } else if ("CHECK".equals(type)) {
                    g2.drawLine(3, 7, 6, 10);
                    g2.drawLine(6, 10, 12, 4);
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