package canteen_project.controller;

import java.io.File;
import java.util.List;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.TableModelEvent;
import javax.swing.filechooser.FileNameExtensionFilter;

import canteen_project.model.CanteenStaff;
import canteen_project.model.CanteenStorage;
import canteen_project.model.MenuItem;
import canteen_project.model.Order;
import canteen_project.view.AdminView;
import canteen_project.view.LoginView;

public class AdminController {
    private AdminView view;
    private CanteenStaff staff;
    private String selectedPhotoPath = "";
    private boolean isRefreshingOrders = false;
    private boolean isRefreshingMenu = false;

    public AdminController(AdminView view, String adminUsername) {
        this.view = view;
        this.staff = new CanteenStaff("STAFF-01", adminUsername, "Day Shift");

        refreshOrdersTable();
        refreshMenuTable();
        view.showCard("ORDERS");
        initListeners();
    }

    private void initListeners() {
        view.getViewOrdersButton().addActionListener(e -> {
            refreshOrdersTable();
            view.showCard("ORDERS");
        });

        view.getManageMenuButton().addActionListener(e -> {
            refreshMenuTable();
            view.showCard("MENU");
        });

        view.getLogoutButton().addActionListener(e -> logout());
        view.getRefreshButton().addActionListener(e -> refreshOrdersTable());

        view.getOrdersModel().addTableModelListener(e -> {
            if (isRefreshingOrders) {
                return;
            }
            if (e.getType() == TableModelEvent.UPDATE && e.getColumn() == 4) {
                int row = e.getFirstRow();
                if (row >= 0 && row < view.getOrdersModel().getRowCount()) {
                    String orderId = (String) view.getOrdersModel().getValueAt(row, 0);
                    String chosenStatus = (String) view.getOrdersModel().getValueAt(row, 4);
                    handleInlineStatusChange(orderId, chosenStatus);
                }
            }
        });

        view.getMenuModel().addTableModelListener(e -> {
            if (isRefreshingMenu) {
                return;
            }
            if (e.getType() == TableModelEvent.UPDATE && e.getColumn() == 5) {
                int row = e.getFirstRow();
                if (row >= 0 && row < view.getMenuModel().getRowCount()) {
                    String chosenAvail = (String) view.getMenuModel().getValueAt(row, 5);
                    handleInlineAvailabilityChange(row, chosenAvail);
                }
            }
        });

        view.getChoosePhotoButton().addActionListener(e -> chooseNewItemPhoto());
        view.getAddButton().addActionListener(e -> addMenuItem());
        view.getUpdatePhotoButton().addActionListener(e -> updateExistingItemPhoto());
        view.getDeleteButton().addActionListener(e -> deleteMenuItem());
    }

    private void refreshOrdersTable() {
        isRefreshingOrders = true;
        try {
            view.getOrdersModel().setRowCount(0);
            for (Order order : CanteenStorage.getOrders()) {
                view.getOrdersModel().addRow(new Object[]{
                    order.getOrderId(),
                    order.getItemsSummary(),
                    order.getTotalQuantity(),
                    String.format("%.2f", order.getTotalPrice()),
                    order.getStatus()
                });
            }
        } finally {
            isRefreshingOrders = false;
        }
    }

    private void refreshMenuTable() {
        isRefreshingMenu = true;
        try {
            view.getMenuModel().setRowCount(0);
            for (MenuItem item : CanteenStorage.getMenuItems()) {
                view.getMenuModel().addRow(new Object[]{
                    item.getItemId(),
                    item.getImagePath(),
                    item.getName(),
                    item.getCategory(),
                    String.format("%.2f", item.getPrice()),
                    item.isAvailable() ? "Yes" : "No"
                });
            }
        } finally {
            isRefreshingMenu = false;
        }
    }

    private void handleInlineStatusChange(String orderId, String newStatus) {
        String currentStatus = "";
        for (Order o : CanteenStorage.getOrders()) {
            if (o.getOrderId().equals(orderId)) {
                currentStatus = o.getStatus();
                break;
            }
        }

        if (currentStatus.equalsIgnoreCase(newStatus)) {
            return;
        }

        if ("Completed".equalsIgnoreCase(currentStatus)) {
            JOptionPane.showMessageDialog(view, "This order is already Completed and cannot be updated.", "Order Locked", JOptionPane.WARNING_MESSAGE);
            refreshOrdersTable();
            return;
        }

        if ("Ready".equalsIgnoreCase(currentStatus) && !"Completed".equalsIgnoreCase(newStatus)) {
            JOptionPane.showMessageDialog(view, "Order is already Ready. You can only mark it as Completed.", "Invalid Transition", JOptionPane.WARNING_MESSAGE);
            refreshOrdersTable();
            return;
        }

        staff.updateOrderStatus(orderId, newStatus);
        refreshOrdersTable();
    }

    private void handleInlineAvailabilityChange(int row, String chosenAvail) {
        List<MenuItem> items = CanteenStorage.getMenuItems();
        if (row < 0 || row >= items.size()) {
            return;
        }
        boolean targetAvailable = "Yes".equalsIgnoreCase(chosenAvail);
        if (items.get(row).isAvailable() != targetAvailable) {
            staff.toggleMenuAvailability(row);
        }
        refreshMenuTable();
    }

    private String pickImageFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Meal Photo");
        chooser.setFileFilter(new FileNameExtensionFilter("Image Files (JPG, PNG, WEBP)", "jpg", "jpeg", "png", "webp"));
        int result = chooser.showOpenDialog(view);
        if (result == JFileChooser.APPROVE_OPTION && chooser.getSelectedFile() != null) {
            return chooser.getSelectedFile().getAbsolutePath();
        }
        return null;
    }

    private void chooseNewItemPhoto() {
        String path = pickImageFile();
        if (path != null) {
            selectedPhotoPath = path;
            String fileName = new File(path).getName();
            if (fileName.length() > 16) {
                fileName = fileName.substring(0, 13) + "...";
            }
            view.setSelectedPhotoLabel(fileName);
        }
    }

    private void updateExistingItemPhoto() {
        if (view.getMenuTable().isEditing()) {
            view.getMenuTable().getCellEditor().stopCellEditing();
        }
        int row = view.getMenuTable().getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Select a menu item first.", "No Item Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String path = pickImageFile();
        if (path != null) {
            CanteenStorage.updateMenuItemImage(row, path);
            refreshMenuTable();
        }
    }

    private void addMenuItem() {
        String name = view.getNameField().getText().trim();
        String category = (String) view.getCategoryBox().getSelectedItem();
        String priceText = view.getPriceField().getText().trim();

        if (name.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Enter both item name and price.", "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            if (price <= 0) {
                JOptionPane.showMessageDialog(view, "Price must be greater than zero.", "Invalid Price", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int newId = CanteenStorage.getNextMenuId();
            staff.addMenuItem(new MenuItem(newId, name, category, price, true, selectedPhotoPath));
            refreshMenuTable();
            view.getNameField().setText("");
            view.getPriceField().setText("");
            selectedPhotoPath = "";
            view.setSelectedPhotoLabel("No photo");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Enter a valid numeric price.", "Invalid Price", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteMenuItem() {
        if (view.getMenuTable().isEditing()) {
            view.getMenuTable().getCellEditor().stopCellEditing();
        }
        int row = view.getMenuTable().getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Select a menu item first.", "No Item Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String itemName = (String) view.getMenuModel().getValueAt(row, 2);
        int confirm = JOptionPane.showConfirmDialog(
            view,
            "Delete \"" + itemName + "\" from the menu?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            staff.removeMenuItem(row);
            refreshMenuTable();
            refreshOrdersTable();
        }
    }

    private void logout() {
        LoginView loginView = new LoginView();
        new LoginController(loginView);
        loginView.setVisible(true);
        view.dispose();
    }
}