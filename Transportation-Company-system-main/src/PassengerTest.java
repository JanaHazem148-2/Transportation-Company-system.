import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PassengerTest {
    private static final String FILENAME = "employees.txt";
    public static void main(String[] args) {
        File file = new File("passengers.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("users.txt file created successfully.");
            } catch (IOException e) {
                System.out.println("Failed to create users.txt file: " + e.getMessage());
                return;
            }
        }
        List<Passenger> passengers = readPassengersFromFile("passenger.txt");
        // Test displayProfile
        Passenger passenger = new Passenger("Hany", 12345, "Economy",
                "Trip A", "Hany_M", "Hany@transportation.com", "ash5566");
        passenger.displayProfile();

        // Test selectTrips
        System.out.println(" selectTrips:");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter trip details:");
        String tripDetails = scanner.nextLine();
        passenger.selectTrips(name, tripDetails);

        // Test bookTickets
        System.out.println("bookTickets:");
        System.out.println("Enter your name:");
        String bookingName = scanner.nextLine();
        System.out.println("Enter number of tickets:");
        int ticketCount = scanner.nextInt();
        passenger.bookTickets(bookingName, ticketCount);

        // Test review
        System.out.println("review:");
        passenger.review();

        // Test cancelTicket() method
        System.out.println("cancelTicket:");
        System.out.println("Enter your name:");
        String cancelName = scanner.nextLine();
        System.out.println("Enter trip details to cancel:");
        String cancelTripDetails = scanner.nextLine();
        passenger.cancelTicket(cancelName, cancelTripDetails);


        // Test reading passengers from file
        List<Passenger>passenger1=readPassengersFromFile("passenger.txt");
        if (passenger1!= null){
            for (Passenger p:passengers){
                p.displayProfile();
    }
    }
        // Test writing passengers to file
        System.out.println("writePassengersToFile:");
        writePassengersToFile(passengers, "passenger.txt");

        // Test adding a new passenger to file
        System.out.println("addPassengerToFile:");
        Passenger newPassenger = new Passenger("New Passenger", 54321, "Business", "Trip B",
                "new passenger", "newpassenger@example.com", "password");
        addPassengerToFile(newPassenger, "passenger.txt");

        scanner.close();
    }

    // Method to read passengers from file
    public static List<Passenger> readPassengersFromFile(String fileName) {
        List<Passenger> passengers = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File("passenger.txt"))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    String passengerName = parts[0];
                    int passengerID = Integer.parseInt(parts[1]);
                    String ticketType = parts[2];
                    String tripDetails = parts[3];
                    String username = parts[4];
                    String email = parts[5];
                    String password = parts[6];
                    passengers.add(new Passenger(passengerName, passengerID, ticketType, tripDetails,
                            username, email, password));
                } else {
                    System.out.println("Invalid data format in file.");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
        return passengers;
    }

    // Method to write passengers to file
    public static void writePassengersToFile(List<Passenger> passengers, String fileName) {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("passenger.txt")))) {
            for (Passenger passenger : passengers) {
                writer.println(passenger.getPassengerName() + "," +
                        passenger.getPassengerID() + "," +
                        passenger.getTicketType() + "," +
                        passenger.getTripDetails() + "," +
                        passenger.getUsername() + "," +
                        passenger.getEmail() + "," +
                        passenger.getPassword());
            }
            System.out.println("Passengers data written to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Method to append a new passenger to the file
    public static void addPassengerToFile(Passenger passenger, String fileName) {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("passenger.txt", true)))) {
            writer.println(passenger.getPassengerName() + "," +
                    passenger.getPassengerID() + "," +
                    passenger.getTicketType() + "," +
                    passenger.getTripDetails() + "," +
                    passenger.getUsername() + "," +
                    passenger.getEmail() + "," +
                    passenger.getPassword());
            System.out.println("New passenger added to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}




