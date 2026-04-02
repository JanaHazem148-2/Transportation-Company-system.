
import java.util.Scanner;
public class TripTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter trip details:");
        System.out.print("Type of trip: ");
        String typeOfTrip = scanner.nextLine();

        System.out.print("Source: ");
        String source = scanner.nextLine();

        System.out.print("Destination: ");
        String destination = scanner.nextLine();

        System.out.print("Number of stops: ");
        int numberOfStops = scanner.nextInt();

        System.out.print("Available seats: ");
        int availableSeats = scanner.nextInt();

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        Trip trip1 = new Trip(typeOfTrip, price, source, destination, true, numberOfStops, availableSeats);

        // Display trip information
        System.out.println("Trip details:");
        System.out.println(trip1);

        scanner.close();
    }
}


