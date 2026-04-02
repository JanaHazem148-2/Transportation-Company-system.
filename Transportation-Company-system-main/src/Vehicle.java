public class Vehicle {
    private String VehicleType;
    private int Capacity;
    private String LicensePlate;
    Vehicle (String VehicleType,int Capacity,String LicensePlate){
        this.VehicleType=VehicleType;//bus,minibus, limousine
        this.Capacity=Capacity;
        this.LicensePlate=LicensePlate;
    }
    public String getVehicleType(){
        return VehicleType;
    }

    public void setVehicleType(String vehicleType) {
        VehicleType = vehicleType;
    }
    public int getCapacity(){
        return Capacity;
    }

    public void setCapacity(int capacity) {
        Capacity = capacity;
    }

    public String getLicensePlate(){
        return LicensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        LicensePlate = licensePlate;
    }
    public void displayInfo(){
        System.out.println("Type:"+VehicleType);
        System.out.println("Capacity:"+Capacity);
        System.out.println("License Plate is :"+LicensePlate);
    }

}
