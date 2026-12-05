package canteen_project.controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import canteen_project.model.CanteenStorage;
import canteen_project.model.Customer;
import canteen_project.model.MenuItem;
import canteen_project.model.Order;
import canteen_project.model.OrderItem;
import canteen_project.view.CustomerView;
import canteen_project.view.LoginView;

public class CustomerController {
    private CustomerView view;
    private Customer customer;
    private List<MenuItem> availableItems;
    private List<OrderItem> cartItems;

    public CustomerController(CustomerView view) {
        this.view = view;
        this.customer = new Customer("CUST-01", "Student Customer", "24-1001-231");
        this.availableItems = new ArrayList<>();
        this.cartItems = new ArrayList<>();

        loadAvailableMenu();
        initListeners();
    }

    private void initListeners() {
        view.getAddToOrderButton().addActionListener(e -> addSelectedToCart());
        view.getRemoveItemButton().addActionListener(e -> removeSelectedFromCart());
        view.getPlaceOrderButton().addActionListener(e -> submitOrder());
        view.getViewStatusButton().addActionListener(e -> showOrderStatuses());
        view.getBackButton().addActionListener(e -> goBackToLogin());
    }

    private void loadAvailableMenu() {
        availableItems.clear();
        view.getMenuModel().setRowCount(0);
        for (MenuItem item : customer.viewMenu()) {
            if (item.isAvailable()) {
                availableItems.add(item);
                view.getMenuModel().addRow(new Object[]{
                    item.getItemId(),
                    item.getName(),
                    item.getCategory(),
                    String.format("%.2f", item.getPrice())
                });
            }
        }
        view.setMenuCards(availableItems);
    }

    private void addSelectedToCart() {
        int selectedIndex = view.getSelectedMenuIndex();
        if (selectedIndex < 0 || selectedIndex >= availableItems.size()) {
            JOptionPane.showMessageDialog(view, "Click a meal card first to select it.", "No Item Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(view.getQuantityField().getText().trim());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(view, "Quantity must be at least 1.", "Invalid Quantity", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Enter a valid number for quantity.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        MenuItem selectedMenu = availableItems.get(selectedIndex);
        boolean found = false;
        for (int i = 0; i < cartItems.size(); i++) {
            OrderItem existing = cartItems.get(i);
            if (existing.getMenuItem().getItemId() == selectedMenu.getItemId()) {
                int newQty = existing.getQuantity() + qty;
                cartItems.set(i, new OrderItem(selectedMenu, newQty));
                found = true;
                break;
            }
        }
        if (!found) {
            cartItems.add(new OrderItem(selectedMenu, qty));
        }

        view.getQuantityField().setText("1");
        refreshCart();
    }

    private void removeSelectedFromCart() {
        int selectedRow = view.getCartTable().getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(view, "Select an item in your order summary to remove.", "No Item Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        cartItems.remove(selectedRow);
        refreshCart();
    }

    private void refreshCart() {
        view.getCartModel().setRowCount(0);
        double total = 0.0;
        for (OrderItem item : cartItems) {
            double subtotal = item.computeSubtotal();
            total += subtotal;
            view.getCartModel().addRow(new Object[]{
                item.getMenuItem().getName(),
                item.getQuantity(),
                String.format("%.2f", subtotal)
            });
        }
        view.setTotalText("Total Price: PHP " + String.format("%.2f", total));
    }

    private void submitOrder() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Add at least one item before placing an order.", "Empty Order", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Order placedOrder = customer.placeOrder(new ArrayList<>(cartItems));
        String receiptHtml = "<html><body style='width:280px; font-family:Segoe UI,sans-serif;'>"
            + "<h3 style='color:#1e3a8a; margin:0 0 6px 0;'>Order Placed Successfully</h3>"
            + "<p style='margin:3px 0;'><b>Order ID:</b> " + placedOrder.getOrderId() + "</p>"
            + "<p style='margin:3px 0;'><b>Items:</b> " + placedOrder.getItemsSummary() + "</p>"
            + "<p style='margin:3px 0;'><b>Total Price:</b> PHP " + String.format("%.2f", placedOrder.getTotalPrice()) + "</p>"
            + "<p style='margin:3px 0;'><b>Status:</b> <span style='color:#b45309; font-weight:bold;'>" + placedOrder.getStatus() + "</span></p>"
            + "</body></html>";

        JOptionPane.showMessageDialog(view, receiptHtml, "Order Confirmation", JOptionPane.INFORMATION_MESSAGE);
        cartItems.clear();
        refreshCart();
    }

    private void showOrderStatuses() {
        List<Order> allOrders = CanteenStorage.getOrders();
        if (allOrders.isEmpty()) {
            JOptionPane.showMessageDialog(view, "No orders have been placed yet.", "Order Status", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Color primaryNavy = new Color(30, 58, 138);
        Color bgMain = new Color(241, 245, 249);
        Color borderLight = new Color(203, 213, 225);
        Color textDark = new Color(15, 23, 42);

        JDialog dialog = new JDialog(view, "Order Status Tracker", true);
        dialog.setSize(660, 380);
        dialog.setLocationRelativeTo(view);
        dialog.getContentPane().setBackground(bgMain);
        dialog.setLayout(new BorderLayout(0, 12));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryNavy);
        header.setBorder(new EmptyBorder(12, 18, 12, 18));
        JLabel title = new JLabel("Live Order Status Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        dialog.add(header, BorderLayout.NORTH);

        String[] cols = {"Order ID", "Items", "Qty", "Total (PHP)", "Status"};
        DefaultTableModel statusModel = new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        Runnable populate = () -> {
            statusModel.setRowCount(0);
            for (Order o : CanteenStorage.getOrders()) {
                statusModel.addRow(new Object[]{
                    o.getOrderId(),
                    o.getItemsSummary(),
                    o.getTotalQuantity(),
                    String.format("%.2f", o.getTotalPrice()),
                    o.getStatus()
                });
            }
        };
        populate.run();

        JTable table = new JTable(statusModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(textDark);
        table.setRowHeight(30);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 232, 240));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getColumnModel().getColumn(2).setPreferredWidth(45);
        table.getColumnModel().getColumn(3).setPreferredWidth(95);
        table.getColumnModel().getColumn(4).setPreferredWidth(105);

        JTableHeader tblHeader = table.getTableHeader();
        tblHeader.setBackground(primaryNavy);
        tblHeader.setForeground(Color.WHITE);
        tblHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblHeader.setPreferredSize(new Dimension(tblHeader.getPreferredSize().width, 32));
        tblHeader.setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;
            private Color pillFill = null;

            @Override
            public Component getTableCellRendererComponent(
                JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                JLabel cell = (JLabel) super.getTableCellRendererComponent(
                    tbl, value, isSelected, hasFocus, row, column
                );
                cell.setBorder(new EmptyBorder(0, 8, 0, 8));
                pillFill = null;
                if (!isSelected) {
                    cell.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                }
                String text = value == null ? "" : value.toString();
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                cell.setForeground(textDark);

                if (column == 0 || column == 2 || column == 4) {
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                } else if (column == 3) {
                    cell.setHorizontalAlignment(SwingConstants.RIGHT);
                } else {
                    cell.setHorizontalAlignment(SwingConstants.LEFT);
                }

                if (column == 4) {
                    cell.setFont(new Font("Segoe UI", Font.BOLD, 11));
                    if ("Pending".equalsIgnoreCase(text)) {
                        pillFill = new Color(254, 243, 199);
                        cell.setForeground(new Color(180, 83, 9));
                    } else if ("Preparing".equalsIgnoreCase(text)) {
                        pillFill = new Color(219, 234, 254);
                        cell.setForeground(new Color(29, 78, 216));
                    } else if ("Ready".equalsIgnoreCase(text)) {
                        pillFill = new Color(204, 251, 241);
                        cell.setForeground(new Color(15, 118, 110));
                    } else if ("Completed".equalsIgnoreCase(text)) {
                        pillFill = new Color(220, 252, 231);
                        cell.setForeground(new Color(21, 128, 61));
                    }
                }
                return cell;
            }

            @Override
            protected void paintComponent(Graphics g) {
                if (pillFill != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRect(0, 0, getWidth(), getHeight());
                    int pillW = Math.min(getWidth() - 14, 84);
                    int pillH = 20;
                    int px = (getWidth() - pillW) / 2;
                    int py = (getHeight() - pillH) / 2;
                    g2.setColor(pillFill);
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
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        JPanel tableWrap = new JPanel(new BorderLayout());
        tableWrap.setOpaque(false);
        tableWrap.setBorder(new EmptyBorder(0, 16, 0, 16));
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new CompoundBorder(new LineBorder(borderLight, 1), new EmptyBorder(0, 0, 0, 0)));
        tableWrap.add(scroll, BorderLayout.CENTER);
        dialog.add(tableWrap, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new CompoundBorder(
            javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, borderLight),
            new EmptyBorder(2, 12, 2, 12)
        ));

        JButton refreshDialogBtn = new JButton("Refresh");
        refreshDialogBtn.setBackground(new Color(37, 99, 235));
        refreshDialogBtn.setForeground(Color.WHITE);
        refreshDialogBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshDialogBtn.setFocusPainted(false);
        refreshDialogBtn.setBorderPainted(false);
        refreshDialogBtn.setOpaque(true);
        refreshDialogBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshDialogBtn.setBorder(new EmptyBorder(7, 14, 7, 14));
        refreshDialogBtn.addActionListener(e -> populate.run());

        JButton closeDialogBtn = new JButton("Close");
        closeDialogBtn.setBackground(new Color(100, 116, 139));
        closeDialogBtn.setForeground(Color.WHITE);
        closeDialogBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        closeDialogBtn.setFocusPainted(false);
        closeDialogBtn.setBorderPainted(false);
        closeDialogBtn.setOpaque(true);
        closeDialogBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeDialogBtn.setBorder(new EmptyBorder(7, 14, 7, 14));
        closeDialogBtn.addActionListener(e -> dialog.dispose());

        footer.add(refreshDialogBtn);
        footer.add(closeDialogBtn);
        dialog.add(footer, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void goBackToLogin() {
        LoginView loginView = new LoginView();
        new LoginController(loginView);
        loginView.setVisible(true);
        view.dispose();
    }
}