import java.util.ArrayList;
import  java.util.List;
public class Trip {
    private String TypeOfTrip;
    private double price;
    private String Source;
    private String Destination;
    private boolean One_Way;
    private int numberOfStops;
    private int availableSeats;
    private ArrayList<String> Trips;
    private List<Driver> assignedDriver;
    public Trip(String typeOfTrip, String source, String destination,
                int numberOfStops, int availableSeats, double price) {
    }

    public Trip(String TypeOfTrip, double price, String Source, String Destination,
                boolean One_Way, int numberOfStops, int availableSeats) {
        this.TypeOfTrip = TypeOfTrip;
        this.price = price;
        this.Source = Source;
        this.Destination = Destination;
        this.One_Way = One_Way;
        this.numberOfStops = numberOfStops;
        this.availableSeats = availableSeats;
        this.Trips = new ArrayList<>();
        this.assignedDriver = new ArrayList<>();
    }
    public String getTypeOfTrip() {
        return TypeOfTrip;
    }

    public void setTypeOfTrip(String typeOfTrip) {
        TypeOfTrip = typeOfTrip;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getSource() {
        return Source;
    }

    public void setSource(String source) {
        Source = source;
    }

    public String getDestination() {
        return Destination;
    }

    public void setDestination(String destination) {
        Destination = destination;
    }

    public boolean isOne_Way() {
        if (isOne_Way() == true) {
            System.out.println("your ticket is One_Way");
        } else {
            System.out.println("your ticket is A round-Trip ticket");
        }
        return isOne_Way();
    }

    public void setOne_Way(boolean one_Way) {
        One_Way = one_Way;
    }

    public int getNumberOfStops() {
        return numberOfStops;
    }

    public void setNumberOfStops(int numberOfStops) {
        this.numberOfStops = numberOfStops;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    public ArrayList<String> getTrips() {
        return Trips;
    }
    public void setTrips(ArrayList<String> trips) {
        Trips = trips;
    }
    public void addTrip(String trip) {
        Trips.add(trip);
    }
    public void removeTrip(String trip) {
        Trips.remove(trip);
    }
    public void assignDriver(Manager manager, Driver driver) {
        if (manager != null && manager instanceof Manager) {
            assignedDriver.add(driver);
            System.out.println("Driver:" + driver.getDriverName() +
                    "this trip has been assigned successfully by:" + manager.getMangerName());
        } else {
            System.out.println("Only a manager can assign a driver to a trip");
        }
    }

    public String toString() {
        return "Trip{" +
                "type='" + TypeOfTrip + '\'' +
                ", source='" + Source + '\'' +
                ", destination='" + Destination + '\'' +
                ", numberOfStops=" + numberOfStops +
                ", availableSeats=" + availableSeats +
                ", price=" + price +
                '}';
    }
}
