package canteen_project.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class LoginView extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Color BG_MAIN = new Color(241, 245, 249);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color PRIMARY_NAVY = new Color(30, 58, 138);
    private static final Color SUBTITLE_LIGHT = new Color(219, 234, 254);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color BORDER_LIGHT = new Color(203, 213, 225);
    private static final Color BTN_BLUE = new Color(37, 99, 235);
    private static final Color BTN_GREEN = new Color(22, 163, 74);
    private static final Color STATUS_RED = new Color(220, 38, 38);

    private JPanel panel;
    private JLabel labelTitle;
    private JLabel labelUser;
    private JTextField userText;
    private JLabel labelPass;
    private JPasswordField passText;
    private JButton loginBtn;
    private JButton customerBtn;
    private JLabel statusLabel;

    public LoginView() {
        setTitle("Canteen Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 445);
        setResizable(false);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout());

        JPanel bannerPanel = new JPanel();
        bannerPanel.setLayout(new BoxLayout(bannerPanel, BoxLayout.Y_AXIS));
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(18, 24, 18, 24));

        labelTitle = new JLabel("Canteen Ordering System", SwingConstants.CENTER);
        labelTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelTitle.setForeground(Color.WHITE);
        labelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Sign in as Canteen Staff or Order as Customer", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(SUBTITLE_LIGHT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bannerPanel.add(labelTitle);
        bannerPanel.add(Box.createVerticalStrut(4));
        bannerPanel.add(subtitleLabel);
        add(bannerPanel, BorderLayout.NORTH);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(BG_MAIN);
        centerWrapper.setBorder(new EmptyBorder(18, 24, 20, 24));

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BG_CARD);
        panel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(18, 22, 16, 22)
        ));

        labelUser = new JLabel("Username");
        labelUser.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelUser.setForeground(TEXT_DARK);
        labelUser.setAlignmentX(Component.LEFT_ALIGNMENT);

        userText = new JTextField();
        styleInputField(userText);

        labelPass = new JLabel("Password");
        labelPass.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelPass.setForeground(TEXT_DARK);
        labelPass.setAlignmentX(Component.LEFT_ALIGNMENT);

        passText = new JPasswordField();
        styleInputField(passText);

        loginBtn = new JButton("Staff Login");
        styleButton(loginBtn, BTN_BLUE);

        JPanel dividerRow = new JPanel(new GridLayout(1, 3, 8, 0));
        dividerRow.setOpaque(false);
        dividerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        dividerRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator leftSep = new JSeparator(SwingConstants.HORIZONTAL);
        leftSep.setForeground(BORDER_LIGHT);
        JLabel orLabel = new JLabel("OR", SwingConstants.CENTER);
        orLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        orLabel.setForeground(TEXT_MUTED);
        JSeparator rightSep = new JSeparator(SwingConstants.HORIZONTAL);
        rightSep.setForeground(BORDER_LIGHT);

        JPanel leftSepWrap = new JPanel(new BorderLayout());
        leftSepWrap.setOpaque(false);
        leftSepWrap.setBorder(new EmptyBorder(9, 0, 0, 0));
        leftSepWrap.add(leftSep, BorderLayout.CENTER);

        JPanel rightSepWrap = new JPanel(new BorderLayout());
        rightSepWrap.setOpaque(false);
        rightSepWrap.setBorder(new EmptyBorder(9, 0, 0, 0));
        rightSepWrap.add(rightSep, BorderLayout.CENTER);

        dividerRow.add(leftSepWrap);
        dividerRow.add(orLabel);
        dividerRow.add(rightSepWrap);

        customerBtn = new JButton("Order as Customer");
        styleButton(customerBtn, BTN_GREEN);

        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(STATUS_RED);
        statusLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(labelUser);
        panel.add(Box.createVerticalStrut(5));
        panel.add(userText);
        panel.add(Box.createVerticalStrut(12));
        panel.add(labelPass);
        panel.add(Box.createVerticalStrut(5));
        panel.add(passText);
        panel.add(Box.createVerticalStrut(16));
        panel.add(loginBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(dividerRow);
        panel.add(Box.createVerticalStrut(10));
        panel.add(customerBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(statusLabel);

        centerWrapper.add(panel, BorderLayout.CENTER);
        add(centerWrapper, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }

    private void styleInputField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT_DARK);
        field.setBackground(Color.WHITE);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        field.setPreferredSize(new Dimension(340, 34));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        button.setPreferredSize(new Dimension(340, 36));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBorder(new EmptyBorder(8, 16, 8, 16));
    }

    public String getUsername() {
        return userText.getText().trim();
    }

    public String getPassword() {
        return new String(passText.getPassword());
    }

    public void setStatusMessage(String message) {
        statusLabel.setText((message == null || message.isEmpty()) ? " " : message);
    }

    public JButton getLoginButton() {
        return loginBtn;
    }

    public JButton getCustomerButton() {
        return customerBtn;
    }
}