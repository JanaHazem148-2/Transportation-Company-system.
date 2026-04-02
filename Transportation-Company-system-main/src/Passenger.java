import java.io.*;
import java.util.List;
import java.util.Scanner;
    public class Passenger extends User {
        private String PassengerName;
        private int PassengerID;
        private String ticketType;
        private String tripDetails;
        public Passenger(String PassengerName, int PassengerID, String ticketType,
                         String tripDetails, String username, String Email, String password) {
            super(username, Email, password);
            this.PassengerName = PassengerName;
            this.PassengerID = PassengerID;
            this.ticketType = ticketType;
            this.tripDetails = tripDetails;
        }

        public String getUsername() {
            return super.getUsername();
        }
        public String getEmail() {
            return super.getEmail();
        }
        public void setEmail(String email) {
            super.setEmail(email);
        }

        public void setUsername(String username) {
            super.setUsername(username);
        }

        public String getPassword() {
            return super.getPassword();
        }

        public void setPassword(String password) {
            super.setPassword(password);
        }

        public String getPassengerName() {
            return PassengerName;
        }

        public int getPassengerID() {
            return PassengerID;
        }

        public String getTicketType() {
            return ticketType;
        }

        public void setTicketType(String ticketType) {
            this.ticketType = ticketType;
        }

        public String getTripDetails() {
            return tripDetails;
        }

        public void setTripDetails(String tripDetails) {
            this.tripDetails = tripDetails;
        }

        public void selectTrips(String name, String tripDetails) {
            Scanner s = new Scanner(System.in);
            String PassengerName = s.nextLine();
            tripDetails = s.nextLine();
            System.out.println(PassengerName + " has selected trip: " + tripDetails);
        }

        public void bookTickets(String bookingName, int ticketCount) {
            Scanner s = new Scanner(System.in);
            System.out.println("enter your Name");
            String name = s.nextLine();
            System.out.println("enter Number Of Ticket");
            int ticket = s.nextInt();
            System.out.println("Your Reservation has been confirmed for " + ticket + " Ticket(s) for" + name);

        }

        public void review() {
            Scanner s = new Scanner(System.in);
            System.out.println(PassengerName + "'s ticket details:");
            System.out.println("Name: " + PassengerName);
            String name = s.nextLine();
            System.out.println("ID: " + PassengerID);
            int Id = s.nextInt();
            System.out.println("Ticket Type: " + ticketType);
            String ticketType = s.nextLine();
            System.out.println("Trip Details: " + tripDetails);
            String tripDetails = s.nextLine();
        }

        public void cancelTicket(String cancelName, String cancelTripDetails) {
            Scanner s = new Scanner(System.in);
            String name = s.nextLine();
            String tripDetails = s.nextLine();
            System.out.println(name + " has canceled the ticket for trip: " + tripDetails);
        }

        public void displayProfile() {
            System.out.println("Passenger Profile:");
            System.out.println("Name: " + PassengerName);
            System.out.println("ID: " + PassengerID);
            System.out.println("Ticket Type: " + ticketType);
            System.out.println("Trip Details: " + tripDetails);
        }

        public static List<Passenger> readPassengersFromFile(String fileName) {
            try (Scanner scanner = new Scanner(new File(fileName))) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 7) {
                    System.out.println("Invalid data format in file.");
                    return null;
                }

                String passengerName = parts[0];
                int passengerID = Integer.parseInt(parts[1]);
                String ticketType = parts[2];
                String tripDetails = parts[3];
                String username = parts[4];
                String email = parts[5];
                String password = parts[6];
                return (List<Passenger>) new Passenger(passengerName, passengerID, ticketType,
                        tripDetails, username, email, password);
            }
            catch (FileNotFoundException e) {
                System.out.println("File not found: " + fileName);
            } catch (NumberFormatException e) {
                System.out.println("Invalid passenger ID format in file.");
            } catch (Exception e) {
                System.out.println("An error occurred while reading passenger from file: " + e.getMessage());
            }
            return null;
        }

        // Method to write passengers to a file
        public static void writePassengersToFile(List<Passenger> passengers, String fileName) {
            try {
                FileWriter fileWriter = new FileWriter("Passenger.txt");
                PrintWriter printWriter = new PrintWriter(fileWriter);
                for (Passenger passenger : passengers) {
                    printWriter.println(passenger.getPassengerName() + "," + passenger.getPassengerID() + "," +
                            passenger.getTicketType() + "," + passenger.getTripDetails() + "," +
                            passenger.getUsername() + "," +passenger.getEmail()+"," +passenger.getPassword());
                    System.out.println("Passenger data written to file:"+fileName);
                }
                printWriter.close();
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }
        }

        // Method to append a new passenger to the file
        public static void addPassengerToFile(Passenger passenger, String fileName) {
            try {
                FileWriter fileWriter = new FileWriter("Passenger.txt", true);
                PrintWriter printWriter = new PrintWriter(fileWriter);
                printWriter.println(passenger.getPassengerName() + "," + passenger.getPassengerID() + "," +
                        passenger.getTicketType() + "," + passenger.getTripDetails() + "," +
                        passenger.getUsername() + "," + passenger.getEmail()+","+ passenger.getPassword());
                printWriter.close();
            } catch (IOException e) {
                System.out.println("Error appending to file: " + fileName);
            }
        }
    }




