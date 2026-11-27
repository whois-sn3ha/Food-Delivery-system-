
public class Admin extends User {

    // Own property
    private String role;

    // Constructor
    public Admin(String userId, String name,
                 String phoneNumber, String address,
                 String role) {

        super(userId, name, phoneNumber, address);
        this.role = role;
    }

    // Getter
    public String getRole() {
        return role;
    }

    // Admin methods
    public void manageUsers() {
        System.out.println("Admin is managing users.");
    }

    public void viewReports() {
        System.out.println("Displaying system reports.");
    }

    // Method Overriding
    @Override
    public void displayDashboard() {
        System.out.println("Welcome " + getName());
        System.out.println("Admin Dashboard");
        System.out.println("Role: " + role);
    }
}
