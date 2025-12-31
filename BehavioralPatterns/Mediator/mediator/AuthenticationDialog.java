package BehavioralPatterns.Mediator.mediator;

import java.awt.*;
import javax.swing.*;

import BehavioralPatterns.Mediator.components.Component;
import BehavioralPatterns.Mediator.components.Title;
import BehavioralPatterns.Mediator.components.TextBox;
import BehavioralPatterns.Mediator.components.Button;
import BehavioralPatterns.Mediator.components.Checkbox;

public class AuthenticationDialog implements Mediator {
    private Title title;

    private TextBox loginOrRegisterTextField;

    private Checkbox loginCheckbox;
    private Checkbox registerCheckbox;

    private TextBox loginUsername;
    private TextBox loginPassword;
    private TextBox registerUsername;
    private TextBox registerPassword;
    private TextBox registerEmail;

    private Button okButton;
    private Button cancelButton;

    public AuthenticationDialog() {
        createGUI();
    }

    private void createGUI() {
        JFrame frame = new JFrame("Mediator Pattern");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Title
        title = new Title();
        title.setText("Please select login or register");
        title.setMediator(null);
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));

        // Login or Register field
        loginOrRegisterTextField = new TextBox();
        loginOrRegisterTextField.setMediator(this);
        panel.add(new JLabel("Login or Register:"));
        panel.add(loginOrRegisterTextField);
        panel.add(Box.createVerticalStrut(10));

        // Checkboxes
        JPanel checkboxPanel = new JPanel(new FlowLayout());
        loginCheckbox = new Checkbox();
        loginCheckbox.setText("Login");
        loginCheckbox.setMediator(this);
        registerCheckbox = new Checkbox();
        registerCheckbox.setText("Register");
        registerCheckbox.setMediator(this);
        checkboxPanel.add(loginCheckbox);
        checkboxPanel.add(registerCheckbox);
        panel.add(checkboxPanel);
        panel.add(Box.createVerticalStrut(10));

        // Login fields
        panel.add(new JLabel("Login:"));
        loginUsername = new TextBox();
        loginUsername.setMediator(this);
        panel.add(new JLabel("Username:"));
        panel.add(loginUsername);
        loginPassword = new TextBox();
        loginPassword.setMediator(this);
        panel.add(new JLabel("Password:"));
        panel.add(loginPassword);
        panel.add(Box.createVerticalStrut(10));

        // Register fields
        panel.add(new JLabel("Register:"));
        registerUsername = new TextBox();
        registerUsername.setMediator(this);
        panel.add(new JLabel("Username:"));
        panel.add(registerUsername);
        registerPassword = new TextBox();
        registerPassword.setMediator(this);
        panel.add(new JLabel("Password:"));
        panel.add(registerPassword);
        registerEmail = new TextBox();
        registerEmail.setMediator(this);
        panel.add(new JLabel("Email:"));
        panel.add(registerEmail);
        panel.add(Box.createVerticalStrut(10));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        okButton = new Button();
        okButton.setText("OK");
        okButton.setMediator(this);
        cancelButton = new Button();
        cancelButton.setText("Cancel");
        cancelButton.setMediator(this);
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Set initial state
        hideLoginFields();
        hideRegisterFields();
        okButton.setEnabled(false);
    }

    @Override
    public void notify(Component sender, String event) {
        if (sender == loginOrRegisterTextField && event.equals("keypress")) {
            handleLoginOrRegisterInput();
        }

        if (sender == loginCheckbox && event.equals("check")) {
            if (loginCheckbox.isSelected()) {
                title.setText("Login Form");
                registerCheckbox.setSelected(false);
                showLoginFields();
                hideRegisterFields();
                System.out.println("Mediator: Login checkbox selected");
            } else {
                title.setText("Please select login or register");
                hideLoginFields();
            }
            checkOkButton();
        }

        if (sender == registerCheckbox && event.equals("check")) {
            if (registerCheckbox.isSelected()) {
                title.setText("Register Form");
                loginCheckbox.setSelected(false);
                showRegisterFields();
                hideLoginFields();
                System.out.println("Mediator: Register checkbox selected");
            } else {
                title.setText("Please select login or register");
                hideRegisterFields();
            }
            checkOkButton();
        }

        if (sender == okButton && event.equals("click")) {
            if (loginCheckbox.isSelected()) {
                System.out.println("Mediator: Attempting to login...");
                System.out.println("Username: " + loginUsername.getText());
                System.out.println("Password: " + loginPassword.getText());
            } else if (registerCheckbox.isSelected()) {
                System.out.println("Mediator: Attempting to register...");
                System.out.println("Username: " + registerUsername.getText());
                System.out.println("Password: " + registerPassword.getText());
                System.out.println("Email: " + registerEmail.getText());
            }
        }

        if (sender == cancelButton && event.equals("click")) {
            System.out.println("Mediator: Cancelled");
            System.exit(0);
        }
    }

    private void handleLoginOrRegisterInput() {
        String text = loginOrRegisterTextField.getText().toLowerCase();
        if (text.contains("login")) {
            loginCheckbox.setSelected(true);
            notify(loginCheckbox, "check");
        } else if (text.contains("register")) {
            registerCheckbox.setSelected(true);
            notify(registerCheckbox, "check");
        }
    }

    private void showLoginFields() {
        loginUsername.setVisible(true);
        loginPassword.setVisible(true);
    }

    private void hideLoginFields() {
        loginUsername.setVisible(false);
        loginPassword.setVisible(false);
    }

    private void showRegisterFields() {
        registerUsername.setVisible(true);
        registerPassword.setVisible(true);
        registerEmail.setVisible(true);
    }

    private void hideRegisterFields() {
        registerUsername.setVisible(false);
        registerPassword.setVisible(false);
        registerEmail.setVisible(false);
    }

    private void checkOkButton() {
        if (loginCheckbox.isSelected() || registerCheckbox.isSelected()) {
            okButton.setEnabled(true);
        } else {
            okButton.setEnabled(false);
        }
    }
}
