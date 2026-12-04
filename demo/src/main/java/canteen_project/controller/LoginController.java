package canteen_project.controller;

import canteen_project.model.CanteenStaff;
import canteen_project.model.CanteenStorage;
import canteen_project.model.Customer;
import canteen_project.model.User;
import canteen_project.view.AdminView;
import canteen_project.view.CustomerView;
import canteen_project.view.LoginView;

public class LoginController {
    private LoginView view;

    public LoginController(LoginView view) {
        this.view = view;
        initListeners();
    }

    private void initListeners() {
        view.getLoginButton().addActionListener(e -> handleLogin());
        view.getCustomerButton().addActionListener(e -> openCustomerView());
    }

    private void handleLogin() {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            view.setStatusMessage("Please enter both username and password.");
            return;
        }

        User authenticatedUser = CanteenStorage.authenticateUser(username, password);

        if (authenticatedUser instanceof CanteenStaff) {
            view.setStatusMessage("");
            AdminView adminView = new AdminView();
            new AdminController(adminView, authenticatedUser.getName());
            adminView.setVisible(true);
            view.dispose();
        } else if (authenticatedUser instanceof Customer || (username.equals("customer") && password.equals("cust123"))) {
            view.setStatusMessage("");
            openCustomerView();
        } else {
            view.setStatusMessage("Invalid username or password. Please try again.");
        }
    }

    private void openCustomerView() {
        CustomerView customerView = new CustomerView();
        new CustomerController(customerView);
        customerView.setVisible(true);
        view.dispose();
    }
}