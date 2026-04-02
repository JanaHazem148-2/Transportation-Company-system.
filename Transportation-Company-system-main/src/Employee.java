import java.util.ArrayList;
/*welcome to class employee...
so, basically employee extend from user class the username and password
where the user enter his username and password and enter his profile as an employee
 */
public class Employee extends User {
    //first, the attributes
    private String employeeName;
    private int employeeID;
    private String TypeOfEmployee;
    private ArrayList<String> assignedTrips;
    private ArrayList<String> manageTrips;
    private ArrayList<Vehicle> Vehicles;
    private ArrayList<Employee> employees;
    public Employee(String Email, String password){
    }
    Employee(String employeeName,String Email,String password, String employeeID, String employeeType) {
        // here we made a  default constructor as I will use it in the main
    }

    public Employee(String Username,String Email,String password, int employeeID, String employeeName,String TypeOfEmployee) {
        super(Username,Email,password);
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.TypeOfEmployee = TypeOfEmployee;
        this.assignedTrips = new ArrayList<>();
        this.manageTrips= new ArrayList<>();
        this.Vehicles = new ArrayList<Vehicle>();
        this.employees = new ArrayList<Employee>();

    }
    public String getUsername() {  //override the username from the UserClaas
        return super.getUsername();
    }
    public String getPassword() {  //override the Password from the UserClaas
        return super.getPassword();
    }
    //getters and setters
    public String getName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }
    public String getTypeOfEmployee() {
        return TypeOfEmployee;
    }
    public void setUsername(String username) {
        super.setUsername(username);
    }
    public void setPassword(String password) {
        super.setPassword(password);
    }

    public void setName(String name) {
        employeeName = employeeName;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public void setTypeOfEmployee(String typeOfEmployee) {
        TypeOfEmployee = typeOfEmployee;
    }
    //here we made a methode to view the assigned trip
    //A driver feature
    public void viewAssignedTrips() {
        if (TypeOfEmployee.equals("Driver")) {
            System.out.println("The assigned trip are:" + assignedTrips);
        } else {
            System.out.println("Only a driver can access to this information");
        }

        try {
            if (TypeOfEmployee!= null && TypeOfEmployee.equals("Driver")){
                System.out.println("The assigned trip are:" + assignedTrips);
            }
            else{
                System.out.println("Error: Only a Driver can access to this information");
            }
        }
        catch (NullPointerException e){
            System.out.println("Error: Null pointer exception occurred:"+ e.getMessage());
        }
        catch (Exception e){
            System.out.println("Error: An error occurred:"+ e.getMessage());
        }
    }
    public void manageTrip(String managing){

        //here we made a methode to manage trip
        // only a manager can manage trip

        if (TypeOfEmployee.equals("Manager")){
            if (managing.equals("add")){
                System.out.println("The Trip has been added successfully");
            }
            else if (managing.equals("cancel")){
                System.out.println("The Trip has been canceled successfully");
            }
            else {
                System.out.println("invalid managing feature");
            }
        }
        else {
            System.out.println("Only a manager can access to this information");
        }
        try {
            if (TypeOfEmployee!= null && managing !=null){
                if(TypeOfEmployee.equals("Manager")){
                    if (managing.equals("add")){
                        System.out.println("The Trip has been added successfully ");
                    }
                    else if (managing.equals("cancel")){
                        System.out.println("The Trip has been canceled successfully");
                    }
                    else {
                        System.out.println("Error: Invalid managing feature");
                    }
                }
                else {
                    System.out.println("Error: Only a manager can access this information");
                }
            }
            else {
                System.out.println("Error: TypeOfEmployee or managing is null");
            }
        }
        catch (Exception e) {
            System.out.println("Error: An error occurred: " + e.getMessage());
        }
    }
    public void addVehicle(Vehicle vehicle) {
        //add\remove vehicle
        //only a manager could do
        if (TypeOfEmployee.equals("Manager")) {
            Vehicles.add(vehicle);
            System.out.println("The wanted vehicle has been added successfully");
        }
        else {
            System.out.println("Only a manager can add vehicles");
            try{
                if (TypeOfEmployee.equals("Manager")){
                    if (vehicle != null){
                        Vehicles.add(vehicle);
                        System.out.println("The wanted vehicle has been added successfully");
                    }
                    else {
                        System.out.println("Error: Null vehicle cannot be added.");
                    }
                }
                else {
                    System.out.println("Error: Only a manager can add vehicles");
            }

            }
            catch (NullPointerException e){
                System.out.println("Error: Null pointer exception occurred:"+ e.getMessage());
            }
            catch (Exception e){
                System.out.println("Error: An error occurred:"+ e.getMessage());
            }

        }
    }
    public void addEmployee(Employee employee) {
        // add\remove employees
        // only a manager could do
        if (TypeOfEmployee.equals("Manager")) {
            employees.add(employee);
            System.out.println("Employee has been added to the system successfully");
        }
        else {
            System.out.println("Only a manager can add an employee");
        }
        try {
        if (TypeOfEmployee != null && employee != null) {
            if (TypeOfEmployee.equals("Manager")) {
                employees.add(employee);
                System.out.println("Employee has been added to the system successfully");
            }
            else {
                System.out.println("Error: Only a manager can add an employee");
            }
        }
        else {
            System.out.println("Error: TypeOfEmployee or employee is null");
        }
    }
        catch (Exception e) {
        System.out.println("Error: An error occurred: " + e.getMessage());
    }
}
    public void generateReport(ArrayList<Vehicle> vehicleList, ArrayList<Employee> employeeList
            , ArrayList<Trip> tripList) {
        // Generate report containing information about vehicles, employees, and trips
        // manager job
        if (TypeOfEmployee.equals("Manager")) {
            System.out.println("Report:");
            System.out.println("Vehicles:");
            for (Vehicle vehicle : vehicleList) {
                System.out.println("Type: " + vehicle.getVehicleType() + ", Capacity: " +
                        vehicle.getCapacity() + ", License Plate: " + vehicle.getLicensePlate());
            }
            System.out.println("\nEmployees:");
            for (Employee employee : employeeList) {
                System.out.println("Name: " + employee.getName() + ", ID: " + employee.getEmployeeID() +
                        ", Type: " + employee.getTypeOfEmployee());
            }
            System.out.println("\nTrips:");
            for (Trip trip : tripList) {
                System.out.println("Type: " + trip.getTrips() + ", Source: " + trip.getSource() +
                        ", Destination: " + trip.getDestination() +
                        ", One Way: " + trip.isOne_Way() + ", Num Stops: " + trip.getNumberOfStops() + ", Available Seats: " + trip.getAvailableSeats() +
                        ", Price: " + trip.getPrice());
            }
        } else {
            System.out.println("Only a manager can generate a Report ");
        }
        try {
            if (TypeOfEmployee != null) {
                if (TypeOfEmployee.equals("Manager")) {
                    System.out.println("Report:");
                    System.out.println("Vehicles:");
                    for (Vehicle vehicle : vehicleList) {
                        System.out.println("Type: " + vehicle.getVehicleType() + ", Capacity: " +
                                vehicle.getCapacity() + ", License Plate: " + vehicle.getLicensePlate());
                    }
                    System.out.println("\nEmployees:");
                    for (Employee employee : employeeList) {
                        System.out.println("Name: " + employee.getName() + ", ID: " + employee.getEmployeeID() +
                                ", Type: " + employee.getTypeOfEmployee());
                    }
                    System.out.println("\nTrips:");
                    for (Trip trip : tripList) {
                        System.out.println("Type: " + trip.getTrips() + ", Source: " + trip.getSource() + ", Destination: " + trip.getDestination() +
                                ", One Way: " + trip.isOne_Way() + ", Num Stops: " + trip.getNumberOfStops() + ", Available Seats: " + trip.getAvailableSeats() +
                                ", Price: " + trip.getPrice());
                    }
                }
                else {
                    System.out.println("Error: Only a manager can generate a Report");
                }
            }
            else {
                System.out.println("Error: TypeOfEmployee is null");
            }
        }
        catch (Exception e) {
            System.out.println("Error: An error occurred: " + e.getMessage());
        }
    }

    public void accessBasicInfo() {
        // Access basic information
        //driver can access the basic information
        if (TypeOfEmployee.equals("Driver")||TypeOfEmployee.equals("Manager")){
            System.out.println("Basic Information:");
            System.out.println("Name: " + getName());
            System.out.println("ID: " + getEmployeeID());
            System.out.println("Type: " + getTypeOfEmployee());
        }
        else {
            System.out.println("only an employee can access this info");
        }
        try {
            if (TypeOfEmployee != null) {
                if (TypeOfEmployee.equals("Driver") || TypeOfEmployee.equals("Manager")) {
                    System.out.println("Basic Information:");
                    System.out.println("Name: " + getName());
                    System.out.println("ID: " + getEmployeeID());
                    System.out.println("Type: " + getTypeOfEmployee());
                }
                else {
                    System.out.println("Error: Only a driver or manager can access this information");
                }
            }
            else {
                System.out.println("Error: TypeOfEmployee is null");
            }
        }
        catch (Exception e) {
            System.out.println("Error: An error occurred: " + e.getMessage());
        }
    }

    public String toString() {
        return "Employee{" +
                "name='" + employeeName + '\'' +
                ", ID='" + employeeID + '\'' +
                ", type='" + TypeOfEmployee + '\'' +
                '}';
    }
}

