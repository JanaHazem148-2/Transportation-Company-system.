public class Manager extends Employee{
    private String ManagerName;
    private String department;
    public Manager(String Email, String password, String ManagerName,String department){
        super(Email,password);
        this.ManagerName=ManagerName;
        this.department=department;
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

    public String getMangerName() {
        return ManagerName;
    }
    public int getEmployeeID() {
        return super.getEmployeeID();
    }
    public void setEmployeeID(int employeeID) {
        super.setEmployeeID(employeeID);
    }

    public void setMangerName(String mangerName) {
        ManagerName = mangerName;
    }
    public String getDepartment(){
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "MangerName='" + ManagerName + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
