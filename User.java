public class User {
    private String userName;
    private String pass;
    private String fullName;
    private String contact;

    public User(String userName, String pass, String fullName, String contact) {
        this.userName = userName;
        this.pass = pass;
        this.fullName = fullName;
        this.contact = contact;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", pass='" + pass + '\'' +
                ", fullName='" + fullName + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}