import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeTest {
    private static final String FILENAME = "employees.txt";

    public static void main(String[] args) {
        File file = new File(FILENAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println(FILENAME + " file created successfully.");
            } catch (IOException e) {
                System.out.println("Failed to create " + FILENAME + " file: " + e.getMessage());
                return;
            }
        }
        Scanner scanner = new Scanner(System.in);

        List<Employee> employees = readEmployeesFromFile();

        System.out.println("Enter employee details:");
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("ID: ");
        String ID = scanner.nextLine();


        Employee employee = new Employee(name, ID);
        employees.add(employee);

        writeEmployeesToFile(employees);

        // Display employee information
        System.out.println("Employee added:");
        System.out.println(employee);

        scanner.close();
    }

    private static void writeEmployeesToFile(List<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            oos.writeObject(employees);
            System.out.println("Employees written to file successfully.");
        } catch (IOException e) {
            System.err.println("Error writing employees to file: " + e.getMessage());
        }
    }

    private static List<Employee> readEmployeesFromFile() {
        List<Employee> employees = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILENAME))) {
            employees = (List<Employee>) ois.readObject();
            System.out.println("Employees read from file successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading employees from file: " + e.getMessage());
        }
        return employees;
    }
}

