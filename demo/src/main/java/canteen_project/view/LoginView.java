package canteen_project.view;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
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
        setSize(460, 540);
        setResizable(false);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout());

        JPanel bannerPanel = new JPanel();
        bannerPanel.setLayout(new BoxLayout(bannerPanel, BoxLayout.Y_AXIS));
        bannerPanel.setBackground(PRIMARY_NAVY);
        bannerPanel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel brandBadge = new JLabel(createVectorIcon("CANTEEN", 34, Color.WHITE));
        brandBadge.setAlignmentX(Component.CENTER_ALIGNMENT);

        labelTitle = new JLabel("Canteen Ordering System", SwingConstants.CENTER);
        labelTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelTitle.setForeground(Color.WHITE);
        labelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Sign in as Canteen Staff or Order as Customer", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(SUBTITLE_LIGHT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bannerPanel.add(brandBadge);
        bannerPanel.add(Box.createVerticalStrut(8));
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
        JPanel userFieldBox = createIconInputBox(userText, "USER");

        labelPass = new JLabel("Password");
        labelPass.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelPass.setForeground(TEXT_DARK);
        labelPass.setAlignmentX(Component.LEFT_ALIGNMENT);

        passText = new JPasswordField();
        JPanel passFieldBox = createIconInputBox(passText, "LOCK");

        loginBtn = new JButton("Staff Login");
        styleButton(loginBtn, BTN_BLUE, createVectorIcon("LOGIN", 16, Color.WHITE));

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
        styleButton(customerBtn, BTN_GREEN, createVectorIcon("BAG", 16, Color.WHITE));

        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(STATUS_RED);
        statusLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(labelUser);
        panel.add(Box.createVerticalStrut(5));
        panel.add(userFieldBox);
        panel.add(Box.createVerticalStrut(12));
        panel.add(labelPass);
        panel.add(Box.createVerticalStrut(5));
        panel.add(passFieldBox);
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

        getRootPane().setDefaultButton(loginBtn);
        setLocationRelativeTo(null);
    }

    private JPanel createIconInputBox(JTextField field, String iconType) {
        JPanel box = new JPanel(new BorderLayout(8, 0));
        box.setBackground(Color.WHITE);
        box.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        box.setPreferredSize(new Dimension(350, 36));
        box.setAlignmentX(Component.LEFT_ALIGNMENT);

        CompoundBorder normalBorder = new CompoundBorder(
            new LineBorder(BORDER_LIGHT, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        );
        CompoundBorder focusBorder = new CompoundBorder(
            new LineBorder(PRIMARY_NAVY, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        );
        box.setBorder(normalBorder);

        JLabel iconLabel = new JLabel(createVectorIcon(iconType, 15, TEXT_MUTED));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT_DARK);
        field.setBackground(Color.WHITE);
        field.setBorder(null);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                box.setBorder(focusBorder);
            }

            @Override
            public void focusLost(FocusEvent e) {
                box.setBorder(normalBorder);
            }
        });

        box.add(iconLabel, BorderLayout.WEST);
        box.add(field, BorderLayout.CENTER);
        return box;
    }

    private void styleButton(JButton button, Color bgColor, Icon icon) {
        Color hoverColor = bgColor.darker();
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setIcon(icon);
        button.setIconTextGap(8);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        button.setPreferredSize(new Dimension(350, 38));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBorder(new EmptyBorder(8, 16, 8, 16));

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
                    g2.fillOval(size / 2 - 2, 6, 4, 4);
                    g2.drawArc(7, 9, size - 14, size - 12, 0, 180);
                    g2.drawLine(6, size - 10, size - 6, size - 10);
                } else if ("USER".equals(type)) {
                    g2.drawOval(5, 2, 5, 5);
                    g2.drawArc(2, 9, 11, 7, 0, 180);
                } else if ("LOCK".equals(type)) {
                    g2.drawRoundRect(3, 7, 9, 7, 2, 2);
                    g2.drawArc(5, 2, 5, 6, 0, 180);
                } else if ("LOGIN".equals(type)) {
                    g2.drawLine(2, 8, 10, 8);
                    g2.drawLine(7, 5, 10, 8);
                    g2.drawLine(7, 11, 10, 8);
                    g2.drawLine(9, 3, 13, 3);
                    g2.drawLine(13, 3, 13, 13);
                    g2.drawLine(9, 13, 13, 13);
                } else if ("BAG".equals(type)) {
                    g2.drawRoundRect(3, 5, 10, 9, 2, 2);
                    g2.drawArc(5, 2, 6, 5, 0, 180);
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