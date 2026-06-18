public class Admin {
    private String adminId;
    private String password;

    public Admin(String adminId, String password) {
        this.adminId = adminId;
        this.password = password;
    }

    public boolean login(String inputId, String inputPassword) {
        return this.adminId.equals(inputId) && this.password.equals(inputPassword);
    }

    public String getAdminId()  { return adminId; }
    public String getPassword() { return password; }
}