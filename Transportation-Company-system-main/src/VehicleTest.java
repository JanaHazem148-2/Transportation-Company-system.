import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

        public class VehicleTest {
            private static final String FILENAME = "vehicles.txt";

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

                List<Vehicle> vehicles = readVehiclesFromFile();

                // Input vehicle details
                System.out.println("Enter vehicle details:");
                System.out.print("Vehicle type: ");
                String vehicleType = scanner.nextLine();

                System.out.print("Capacity: ");
                int capacity = scanner.nextInt();

                System.out.print("License plate: ");
                String licensePlate = scanner.next();

                // Create vehicle object
                Vehicle vehicle = new Vehicle(vehicleType, capacity, licensePlate);
                vehicles.add(vehicle);

                // Write vehicles to file
                writeVehiclesToFile(vehicles);

                // Display vehicle information
                System.out.println("Vehicle added:");
                vehicle.displayInfo();

                scanner.close();
            }

            private static void writeVehiclesToFile(List<Vehicle> vehicles) {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
                    oos.writeObject(vehicles);
                    System.out.println("Vehicles written to file successfully.");
                } catch (IOException e) {
                    System.err.println("Error writing vehicles to file: " + e.getMessage());
                }
            }

            private static List<Vehicle> readVehiclesFromFile() {
                List<Vehicle> vehicles = new ArrayList<>();
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILENAME))) {
                    vehicles = (List<Vehicle>) ois.readObject();
                    System.out.println("Vehicles read from file successfully.");
                } catch (IOException | ClassNotFoundException e) {
                    System.err.println("Error reading vehicles from file: " + e.getMessage());
                }
                return vehicles;
            }
        }
        





