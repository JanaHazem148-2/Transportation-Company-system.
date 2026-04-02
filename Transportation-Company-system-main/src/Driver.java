public class Driver extends Employee {
    private String DriverName;
    private String LicenseNumber;
    private boolean available;

    public Driver( String DriverName,String LicenseNumber,boolean available,String Email,String password ){
        super(Email,password);
        this.DriverName=DriverName;
        this.LicenseNumber=LicenseNumber;
        this.available=available;
    }

    public String getEmail() {
        return super.getEmail();
    }

    public void setEmail(String email) {
        super.setEmail(email);
    }

    public String getPassword() {
        return super.getPassword();
    }

    public void setPassword(String password) {
        super.setPassword(password);
    }

    public String getDriverName() {
        return DriverName;
    }

    public void setDriverName(String driverName) {
        DriverName = driverName;
    }

    public String getLicenseNumber() {
        return LicenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        LicenseNumber = licenseNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    public String toString() {
        return "Driver{" +
                "DriverName='" + DriverName + '\'' +
                ", LicenseNumber='" + LicenseNumber + '\'' +
                ", available=" + available +
                '}';
    }
}