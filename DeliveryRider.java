
public class DeliveryRider extends User {

    // Own property
    private boolean available;

    // Constructor
    public DeliveryRider(String userId, String name,
                         String phoneNumber, String address,
                         boolean available) {

        super(userId, name, phoneNumber, address);
        this.available = available;
    }

    // Getter and Setter
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Rider methods
    public void acceptDelivery() {

        if (available) {
            System.out.println("Delivery accepted.");
            available = false;
        } else {
            System.out.println("Rider is not available.");
        }
    }

    public void updateStatus() {
        System.out.println("Delivery status updated.");
    }

    // Method Overriding
    @Override
    public void displayDashboard() {
        System.out.println("Welcome " + getName());
        System.out.println("Delivery Rider Dashboard");
        System.out.println("Available: " + available);
    }
}
