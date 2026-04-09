package com.fitness.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import com.fitness.model.User;
import com.fitness.service.AuthenticationService;

public class LoginFrame extends JFrame {
    private final AuthenticationService authenticationService;
    private final JTextField emailField;
    private final JPasswordField passwordField;

    public LoginFrame() {
        authenticationService = new AuthenticationService();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        UiTheme.styleTextField(emailField);
        UiTheme.styleTextField(passwordField);

        setTitle("Online Fitness Platform - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(520, 340));
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel rootPanel = UiTheme.createPagePanel();
        rootPanel.setLayout(new BorderLayout());
        rootPanel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        JPanel cardPanel = UiTheme.createCardPanel();
        cardPanel.setLayout(new BorderLayout(0, 16));

        JPanel titlePanel = new JPanel(new BorderLayout(0, 6));
        titlePanel.setOpaque(false);
        titlePanel.add(UiTheme.createTitleLabel("Online Fitness Platform"), BorderLayout.NORTH);
        titlePanel.add(UiTheme.createSubtitleLabel("Track workouts, build consistency, and monitor progress."),
                BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.anchor = GridBagConstraints.WEST;
        constraints.insets = new Insets(6, 0, 4, 0);
        formPanel.add(UiTheme.createFieldLabel("Email"), constraints);

        constraints.gridy++;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;
        constraints.insets = new Insets(0, 0, 10, 0);
        formPanel.add(emailField, constraints);

        constraints.gridy++;
        constraints.fill = GridBagConstraints.NONE;
        constraints.weightx = 0;
        constraints.insets = new Insets(6, 0, 4, 0);
        formPanel.add(UiTheme.createFieldLabel("Password"), constraints);

        constraints.gridy++;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;
        constraints.insets = new Insets(0, 0, 10, 0);
        formPanel.add(passwordField, constraints);

        JButton loginButton = UiTheme.createPrimaryButton("Login");
        JButton registerButton = UiTheme.createSecondaryButton("Create Account");

        loginButton.addActionListener(event -> login());
        registerButton.addActionListener(event -> openRegister());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        cardPanel.add(titlePanel, BorderLayout.NORTH);
        cardPanel.add(formPanel, BorderLayout.CENTER);
        cardPanel.add(buttonPanel, BorderLayout.SOUTH);
        rootPanel.add(cardPanel, BorderLayout.CENTER);
        add(rootPanel);
    }

    private void login() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.");
            return;
        }

        User user = authenticationService.loginUser(email, password);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid email or password.");
            return;
        }

        DashboardFrame dashboardFrame = new DashboardFrame(user);
        dashboardFrame.setVisible(true);
        dispose();
    }

    private void openRegister() {
        SwingUtilities.invokeLater(() -> {
            RegisterFrame registerFrame = new RegisterFrame();
            registerFrame.setVisible(true);
        });
        dispose();
    }
}
