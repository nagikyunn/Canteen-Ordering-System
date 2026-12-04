package canteen_project;

import java.awt.Color;
import java.awt.Font;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import canteen_project.controller.LoginController;
import canteen_project.model.CanteenStorage;
import canteen_project.view.LoginView;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        Font uiFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font boldFont = new Font("Segoe UI", Font.BOLD, 13);
        Color bgMain = new Color(241, 245, 249);
        Color textDark = new Color(15, 23, 42);

        UIManager.put("OptionPane.background", bgMain);
        UIManager.put("Panel.background", bgMain);
        UIManager.put("OptionPane.messageForeground", textDark);
        UIManager.put("OptionPane.messageFont", uiFont);
        UIManager.put("OptionPane.buttonFont", boldFont);
        UIManager.put("TextField.font", uiFont);
        UIManager.put("ComboBox.font", uiFont);
        UIManager.put("Label.font", uiFont);

        CanteenStorage.init();

        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            new LoginController(loginView);
            loginView.setVisible(true);
        });
    }
}