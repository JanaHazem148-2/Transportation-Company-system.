import java.io.*;
public class User {
    private String Username;
    private String Email;
    private String password;

    User() {
    }

    User(String Username,String Email, String password) {
        this.Username = Username;
        this.Email = Email;
        this.password = password;
    }


    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static boolean login(String Email, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(Email) && parts[2].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean register (String username, String email, String password) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true))) {
            bw.write(username + "," + email + "," + password + "," + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    public String toString() {
        return "User{" +
                "Username:'" + Username  +"your Email is:" +Email+" password:'" + password  +
                '}';
    }
}




