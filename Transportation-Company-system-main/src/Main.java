import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Login/register");
        frame.setSize(424, 324);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }
    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        JLabel titleLabel = new JLabel("Login/register");
        titleLabel.setBounds(150, 20, 180, 25);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel);

        JLabel optionLabel = new JLabel("Choose an option:");
        optionLabel.setBounds(50, 60, 120, 25);
        panel.add(optionLabel);

        String[] options = {"Login", "register"};
        JComboBox<String> optionDropdown = new JComboBox<>(options);
        optionDropdown.setBounds(180, 60, 120, 25);
        panel.add(optionDropdown);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 80, 25);
        panel.add(nameLabel);

        JTextField nameText = new JTextField(20);
        nameText.setBounds(180, 100, 160, 25);
        panel.add(nameText);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 140, 80, 25);
        panel.add(emailLabel);

        JTextField emailText = new JTextField(20);
        emailText.setBounds(180, 140, 160, 25);
        panel.add(emailText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 180, 80, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField(20);
        passwordText.setBounds(180, 180, 160, 25);
        panel.add(passwordText);

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(180, 220, 100, 30);
        panel.add(submitButton);

        JLabel statusLabel = new JLabel("");
        statusLabel.setBounds(50, 260, 300, 25);
        panel.add(statusLabel);

        submitButton.addActionListener(e -> {
                    int selectedIndex = optionDropdown.getSelectedIndex();
                    String name = nameText.getText();
                    String email = emailText.getText();
                    String password = new String(passwordText.getPassword());

                    if (selectedIndex == 0) {
                        if (User.login(email, password)) {
                            statusLabel.setText("Login successful");
                        } else {
                            statusLabel.setText("Login failed");
                        }
                    } else if (selectedIndex == 1) {
                        User.register(name, email, password);
                        statusLabel.setText("register successful");
                    }
                }
        );
    }

}



