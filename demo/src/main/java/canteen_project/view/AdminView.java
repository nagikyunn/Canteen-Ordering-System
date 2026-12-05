package canteen_project.view;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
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

    private static final Color BTN_BLUE = new Color(37, 99, 235);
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

    private DefaultTableModel menuModel;
    private JTable menuTable;
    private JTextField nameField;
    private JComboBox<String> categoryBox;
    private JTextField priceField;
    private JButton choosePhotoBtn;
    private JLabel photoFileLabel;
    private JButton addBtn;
    private JButton updatePhotoBtn;
    private JButton deleteBtn;

    public AdminView() {
        setTitle("Admin Dashboard - Canteen Ordering System");
        setSize(950, 610);
        setMinimumSize(new Dimension(880, 560));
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

        JPanel brandRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        brandRow.setOpaque(false);

        JLabel bannerIcon = new JLabel(createVectorIcon("CANTEEN", 36, Color.WHITE));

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

        brandRow.add(bannerIcon);
        brandRow.add(titleStack);

        logoutBtn = new JButton("Logout");
        styleButton(logoutBtn, BTN_RED, Color.WHITE, createVectorIcon("LOGOUT", 15, Color.WHITE));

        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 2));
        logoutWrap.setOpaque(false);
        logoutWrap.add(logoutBtn);

        bannerPanel.add(brandRow, BorderLayout.WEST);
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
        styleOrdersTable(ordersTable);
        ordersTable.getColumnModel().getColumn(0).setPreferredWidth(90);
        ordersTable.getColumnModel().getColumn(1).setPreferredWidth(290);
        ordersTable.getColumnModel().getColumn(2).setPreferredWidth(75);
        ordersTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        ordersTable.getColumnModel().getColumn(4).setPreferredWidth(135);

        ordersTable.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int col = ordersTable.columnAtPoint(e.getPoint());
                int row = ordersTable.rowAtPoint(e.getPoint());
                ordersTable.setCursor(row >= 0 && col == 4
                    ? new Cursor(Cursor.HAND_CURSOR)
                    : Cursor.getDefaultCursor());
            }
        });

        ordersTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Point pt = e.getPoint();
                int row = ordersTable.rowAtPoint(pt);
                int col = ordersTable.columnAtPoint(pt);
                if (row >= 0 && col == 4) {
                    ordersTable.setRowSelectionInterval(row, row);
                    showStatusPopup(row, col);
                }
            }
        });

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
        styleButton(refreshBtn, BTN_BLUE, Color.WHITE, createVectorIcon("REFRESH", 15, Color.WHITE));
        leftActions.add(refreshBtn);

        JLabel hintLabel = new JLabel("Tip: Click any Order Status pill to change status");
        hintLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hintLabel.setForeground(TEXT_MUTED);

        statusBar.add(leftActions, BorderLayout.WEST);
        statusBar.add(hintLabel, BorderLayout.EAST);
        panel.add(statusBar, BorderLayout.SOUTH);

        return panel;
    }

    private void showStatusPopup(int row, int col) {
        JPopupMenu popup = new JPopupMenu();
        popup.setBackground(Color.WHITE);
        popup.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(4, 4, 4, 4)
        ));

        String[] statuses = {"Pending", "Preparing", "Ready", "Completed"};
        for (String status : statuses) {
            JMenuItem item = new JMenuItem(status, createStatusDotIcon(getStatusColor(status)));
            item.setFont(new Font("Segoe UI", Font.BOLD, 12));
            item.setForeground(TEXT_DARK);
            item.setBackground(Color.WHITE);
            item.setIconTextGap(8);
            item.setBorder(new EmptyBorder(6, 10, 6, 16));
            item.setCursor(new Cursor(Cursor.HAND_CURSOR));
            item.addActionListener(ev -> ordersModel.setValueAt(status, row, col));
            popup.add(item);
        }

        Rectangle rect = ordersTable.getCellRect(row, col, true);
        int x = rect.x + Math.max(0, (rect.width - 122) / 2);
        int y = rect.y + rect.height - 4;
        popup.show(ordersTable, x, y);
    }

    private Color getStatusColor(String status) {
        if ("Preparing".equalsIgnoreCase(status)) {
            return new Color(217, 119, 6);
        } else if ("Ready".equalsIgnoreCase(status)) {
            return new Color(13, 148, 136);
        } else if ("Completed".equalsIgnoreCase(status)) {
            return BTN_GREEN;
        }
        return new Color(100, 116, 139);
    }

    private Icon createStatusDotIcon(Color dotColor) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(dotColor);
                g2.fillOval(x, y, 10, 10);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return 10;
            }

            @Override
            public int getIconHeight() {
                return 10;
            }
        };
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));

        String[] columns = {"ID", "Photo", "Menu Item", "Category", "Price (PHP)", "Available"};
        menuModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        menuTable = new JTable(menuModel);
        styleMenuTable(menuTable);
        menuTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        menuTable.getColumnModel().getColumn(1).setPreferredWidth(64);
        menuTable.getColumnModel().getColumn(2).setPreferredWidth(240);
        menuTable.getColumnModel().getColumn(3).setPreferredWidth(95);
        menuTable.getColumnModel().getColumn(4).setPreferredWidth(105);
        menuTable.getColumnModel().getColumn(5).setPreferredWidth(110);

        menuTable.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int col = menuTable.columnAtPoint(e.getPoint());
                int row = menuTable.rowAtPoint(e.getPoint());
                menuTable.setCursor(row >= 0 && col == 5
                    ? new Cursor(Cursor.HAND_CURSOR)
                    : Cursor.getDefaultCursor());
            }
        });

        menuTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Point pt = e.getPoint();
                int row = menuTable.rowAtPoint(pt);
                int col = menuTable.columnAtPoint(pt);
                if (row >= 0 && col == 5) {
                    menuTable.setRowSelectionInterval(row, row);
                    String current = String.valueOf(menuModel.getValueAt(row, 5));
                    String next = "Yes".equalsIgnoreCase(current) ? "No" : "Yes";
                    menuModel.setValueAt(next, row, 5);
                }
            }
        });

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

        nameField = new JTextField(14);
        styleTextField(nameField);

        categoryBox = new JComboBox<>(new String[]{"Meals", "Snacks", "Drinks"});
        categoryBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        categoryBox.setBackground(Color.WHITE);
        categoryBox.setForeground(TEXT_DARK);

        priceField = new JTextField(6);
        styleTextField(priceField);

        choosePhotoBtn = new JButton("Add Photo");
        styleButton(choosePhotoBtn, BTN_BLUE, Color.WHITE, createVectorIcon("CAMERA", 15, Color.WHITE));

        photoFileLabel = new JLabel("No photo");
        photoFileLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        photoFileLabel.setForeground(TEXT_MUTED);

        addBtn = new JButton("Add Item");
        styleButton(addBtn, BTN_GREEN, Color.WHITE, createVectorIcon("PLUS", 15, Color.WHITE));

        addPanel.add(createFieldLabel("Name:"));
        addPanel.add(nameField);
        addPanel.add(createFieldLabel("Category:"));
        addPanel.add(categoryBox);
        addPanel.add(createFieldLabel("Price:"));
        addPanel.add(priceField);
        addPanel.add(choosePhotoBtn);
        addPanel.add(photoFileLabel);
        addPanel.add(addBtn);

        JPanel editRow = new JPanel(new BorderLayout());
        editRow.setOpaque(false);
        editRow.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_LIGHT),
            new EmptyBorder(8, 0, 0, 0)
        ));

        JLabel availHintLabel = new JLabel("Tip: Click any toggle switch to mark an item Yes or No");
        availHintLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        availHintLabel.setForeground(TEXT_MUTED);

        JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        editPanel.setOpaque(false);

        updatePhotoBtn = new JButton("Change Photo");
        deleteBtn = new JButton("Delete Selected");

        styleButton(updatePhotoBtn, BTN_BLUE, Color.WHITE, createVectorIcon("CAMERA", 15, Color.WHITE));
        styleButton(deleteBtn, BTN_RED, Color.WHITE, createVectorIcon("TRASH", 15, Color.WHITE));

        editPanel.add(updatePhotoBtn);
        editPanel.add(deleteBtn);

        editRow.add(availHintLabel, BorderLayout.WEST);
        editRow.add(editPanel, BorderLayout.EAST);

        bottomControls.add(addPanel, BorderLayout.NORTH);
        bottomControls.add(editRow, BorderLayout.SOUTH);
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
        button.setBorder(new EmptyBorder(8, 13, 8, 13));

        for (java.awt.event.MouseListener ml : button.getMouseListeners()) {
            if (ml instanceof HoverListener) {
                button.removeMouseListener(ml);
            }
        }
        button.addMouseListener(new HoverListener(button, bgColor, hoverColor));
    }

    private static class HoverListener extends MouseAdapter {
        private final JButton target;
        private final Color base;
        private final Color hover;

        HoverListener(JButton target, Color base, Color hover) {
            this.target = target;
            this.base = base;
            this.hover = hover;
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            target.setBackground(hover);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            target.setBackground(base);
        }
    }

    private void styleOrdersTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(36);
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
            private Color pillFill = null;
            private String statusLabel = "";

            @Override
            public Component getTableCellRendererComponent(
                JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column
                );
                cell.setBorder(new EmptyBorder(0, 10, 0, 10));
                pillFill = null;
                statusLabel = "";

                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                }

                String text = value == null ? "" : value.toString();
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setForeground(TEXT_DARK);

                if (column == 0 || column == 2) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 3) {
                    cell.setHorizontalAlignment(SwingConstants.RIGHT);
                } else if (column == 4) {
                    pillFill = getStatusColor(text);
                    statusLabel = text;
                    cell.setText("");
                } else {
                    cell.setHorizontalAlignment(SwingConstants.LEFT);
                }

                return cell;
            }

            @Override
            protected void paintComponent(Graphics g) {
                if (pillFill != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                    g2.setColor(getBackground());
                    g2.fillRect(0, 0, getWidth(), getHeight());

                    int pillW = Math.min(getWidth() - 16, 114);
                    int pillH = 26;
                    int px = (getWidth() - pillW) / 2;
                    int py = (getHeight() - pillH) / 2;

                    g2.setColor(pillFill);
                    g2.fillRoundRect(px, py, pillW, pillH, 13, 13);

                    g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    g2.setColor(Color.WHITE);
                    FontMetrics fm = g2.getFontMetrics();
                    int textW = fm.stringWidth(statusLabel);
                    int totalW = textW + 13;
                    int startX = px + (pillW - totalW) / 2;
                    int textY = py + (pillH - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(statusLabel, startX, textY);

                    int cx = startX + textW + 6;
                    int cy = py + pillH / 2 - 2;
                    g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine(cx, cy, cx + 3, cy + 3);
                    g2.drawLine(cx + 3, cy + 3, cx + 6, cy);

                    g2.dispose();
                } else {
                    super.paintComponent(g);
                }
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    private void styleMenuTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setRowHeight(46);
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
            private boolean isToggleColumn = false;
            private boolean isAvailableYes = false;

            @Override
            public Component getTableCellRendererComponent(
                JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column
                );
                cell.setBorder(new EmptyBorder(0, 10, 0, 10));
                cell.setIcon(null);
                isToggleColumn = false;
                isAvailableYes = false;

                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? BG_CARD : ROW_ALT);
                }

                String text = value == null ? "" : value.toString();
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                cell.setForeground(TEXT_DARK);

                if (column == 1) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                    cell.setText("");
                    cell.setIcon(loadThumbnail(text, 36, 36));
                } else if (column == 0 || column == 3) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 4) {
                    cell.setHorizontalAlignment(SwingConstants.RIGHT);
                } else if (column == 5) {
                    isToggleColumn = true;
                    isAvailableYes = "Yes".equalsIgnoreCase(text) || "Available".equalsIgnoreCase(text);
                    cell.setText("");
                } else {
                    cell.setHorizontalAlignment(SwingConstants.LEFT);
                }

                return cell;
            }

            @Override
            protected void paintComponent(Graphics g) {
                if (isToggleColumn) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                    g2.setColor(getBackground());
                    g2.fillRect(0, 0, getWidth(), getHeight());

                    int pillW = 68;
                    int pillH = 26;
                    int px = (getWidth() - pillW) / 2;
                    int py = (getHeight() - pillH) / 2;

                    g2.setColor(isAvailableYes ? BTN_GREEN : BTN_RED);
                    g2.fillRoundRect(px, py, pillW, pillH, pillH, pillH);

                    g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                    g2.setColor(Color.WHITE);
                    FontMetrics fm = g2.getFontMetrics();
                    int textY = py + (pillH - fm.getHeight()) / 2 + fm.getAscent();

                    int knobSize = 18;
                    int knobY = py + (pillH - knobSize) / 2;

                    if (isAvailableYes) {
                        g2.drawString("Yes", px + 11, textY);
                        g2.fillOval(px + pillW - knobSize - 4, knobY, knobSize, knobSize);
                    } else {
                        g2.fillOval(px + 4, knobY, knobSize, knobSize);
                        g2.drawString("No", px + 29, textY);
                    }

                    g2.dispose();
                } else {
                    super.paintComponent(g);
                }
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    private Icon loadThumbnail(String path, int width, int height) {
        if (path != null && !path.isBlank()) {
            File file = new File(path);
            if (file.exists()) {
                ImageIcon raw = new ImageIcon(path);
                Image scaled = raw.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        }
        return createVectorIcon("PHOTO_PLACEHOLDER", width, TEXT_MUTED);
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
                } else if ("ORDERS".equals(type)) {
                    g2.drawRoundRect(3, 2, 10, 12, 2, 2);
                    g2.drawLine(5, 5, 10, 5);
                    g2.drawLine(5, 8, 10, 8);
                    g2.drawLine(5, 11, 8, 11);
                } else if ("MENU".equals(type)) {
                    g2.drawRoundRect(2, 2, 5, 5, 1, 1);
                    g2.drawRoundRect(9, 2, 5, 5, 1, 1);
                    g2.drawRoundRect(2, 9, 5, 5, 1, 1);
                    g2.drawRoundRect(9, 9, 5, 5, 1, 1);
                } else if ("LOGOUT".equals(type)) {
                    g2.drawLine(6, 8, 13, 8);
                    g2.drawLine(10, 5, 13, 8);
                    g2.drawLine(10, 11, 13, 8);
                    g2.drawLine(7, 3, 3, 3);
                    g2.drawLine(3, 3, 3, 13);
                    g2.drawLine(7, 13, 3, 13);
                } else if ("REFRESH".equals(type)) {
                    g2.drawArc(3, 3, 10, 10, 35, 290);
                    g2.drawLine(11, 2, 13, 5);
                    g2.drawLine(13, 5, 10, 6);
                } else if ("PLUS".equals(type)) {
                    g2.drawLine(8, 3, 8, 12);
                    g2.drawLine(3, 8, 12, 8);
                } else if ("CAMERA".equals(type)) {
                    g2.drawRoundRect(2, 4, 12, 9, 2, 2);
                    g2.drawOval(6, 6, 4, 4);
                    g2.drawLine(5, 4, 6, 2);
                    g2.drawLine(6, 2, 10, 2);
                    g2.drawLine(10, 2, 11, 4);
                } else if ("TRASH".equals(type)) {
                    g2.drawLine(3, 4, 12, 4);
                    g2.drawLine(6, 2, 9, 2);
                    g2.drawRoundRect(4, 4, 7, 9, 1, 1);
                    g2.drawLine(6, 7, 6, 10);
                    g2.drawLine(9, 7, 9, 10);
                } else if ("PHOTO_PLACEHOLDER".equals(type)) {
                    g2.setColor(new Color(226, 232, 240));
                    g2.fillRoundRect(1, 1, size - 2, size - 2, 8, 8);
                    g2.setColor(color);
                    g2.drawRoundRect(9, 11, size - 18, size - 20, 3, 3);
                    g2.fillOval(13, 14, 3, 3);
                    g2.drawLine(11, size - 12, 17, 19);
                    g2.drawLine(17, 19, 21, 23);
                    g2.drawLine(21, 23, 25, 17);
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

    private void updateNavStyles(String activeCard) {
        if ("ORDERS".equals(activeCard)) {
            styleButton(viewOrdersBtn, PRIMARY_NAVY, Color.WHITE, createVectorIcon("ORDERS", 15, Color.WHITE));
            styleButton(manageMenuBtn, TAB_INACTIVE_BG, TEXT_DARK, createVectorIcon("MENU", 15, TEXT_DARK));
        } else {
            styleButton(viewOrdersBtn, TAB_INACTIVE_BG, TEXT_DARK, createVectorIcon("ORDERS", 15, TEXT_DARK));
            styleButton(manageMenuBtn, PRIMARY_NAVY, Color.WHITE, createVectorIcon("MENU", 15, Color.WHITE));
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

    public void setSelectedPhotoLabel(String text) {
        photoFileLabel.setText(text == null || text.isEmpty() ? "No photo" : text);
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

    public JButton getChoosePhotoButton() {
        return choosePhotoBtn;
    }

    public JButton getAddButton() {
        return addBtn;
    }

    public JButton getUpdatePhotoButton() {
        return updatePhotoBtn;
    }

    public JButton getDeleteButton() {
        return deleteBtn;
    }
}