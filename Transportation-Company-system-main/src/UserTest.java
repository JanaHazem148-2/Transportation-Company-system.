import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
public class UserTest {
    public static void main(String[] args) {
        // Check if the users.txt file exists, create it if it doesn't
        File file = new File("users.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("users.txt file created successfully.");
            } catch (IOException e) {
                System.out.println("Failed to create users.txt file: " + e.getMessage());
                return;
            }
        }
        Scanner scanner = new Scanner(System.in);


        System.out.println("Welcome to our Transportation company System!");

        while (true) {
            System.out.println("\nEnter 'login' to login, 'register' to register, or 'exit' to quit:");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("login")) {
                login(scanner);
            } else if (choice.equalsIgnoreCase("register")) {
                register(scanner);
            } else if (choice.equalsIgnoreCase("exit")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }



    private static void login(Scanner scanner) {
        System.out.println("Enter your email:");
        String email = scanner.nextLine();
        System.out.println("Enter your password:");
        String password = scanner.nextLine();
        // Read user data from file
        try {
            Path path = Paths.get("users.txt");
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[1].equals(email) && parts[2].equals(password)) {
                    System.out.println("Login successful. Welcome, " + parts[0]);
                    // Implement actions based on user information
                    if (parts.length >= 4) {
                        String userType = parts[3].trim(); // Assuming userType is the fourth element
                        if (userType.equalsIgnoreCase("employee")) {
                            // Implement employee actions
                            System.out.println("You are logged in as an employee.");
                        } else if (userType.equalsIgnoreCase("passenger")) {
                            // Implement passenger actions
                            System.out.println("You are logged in as a passenger.");
                        } else {
                            System.out.println("Unknown user type.");
                        }
                    }
                    return;
                }
            }
            System.out.println("Login failed. Incorrect email or password.");
        } catch (IOException e) {
            System.out.println("Failed to read users file: " + e.getMessage());
        }
    }



    private static void register(Scanner scanner) {
        System.out.println("Enter your username:");
        String username = scanner.nextLine();
        System.out.println("Enter your email:");
        String email = scanner.nextLine();
        System.out.println("Enter your password:");
        String password = scanner.nextLine();

        // Write user data to file
        try {
            Path path = Paths.get("users.txt");
            String userRecord = username + "," + email + "," + password + "\n";
            Files.write(path, userRecord.getBytes(), Files.exists(path) ?
                    java.nio.file.StandardOpenOption.APPEND : java.nio.file.StandardOpenOption.CREATE);
            System.out.println("Registration successful.");
        } catch (IOException e) {
            System.out.println("Failed to register user: " + e.getMessage());
        }
    }
}
