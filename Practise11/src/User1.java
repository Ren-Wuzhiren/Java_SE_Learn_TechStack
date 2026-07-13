public class User1 {
    private String username;
    private String password;
    private int ID;
    private int phoneNumber;

    public User1() {

    }

    public User1(String username, String password, int ID, int phoneNumber) {
        this.username = username;
        this.password = password;
        this.ID = ID;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
