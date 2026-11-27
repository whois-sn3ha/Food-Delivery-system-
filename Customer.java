
public class Customer extends User {

    // Own property
    private int loyaltyPoints;

    // Constructor
    public Customer(String userId, String name,
                    String phoneNumber, String address,
                    int loyaltyPoints) {

        super(userId, name, phoneNumber, address);
        this.loyaltyPoints = loyaltyPoints;
    }

    // Getter
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    // Method Overloading
    public void placeOrder() {
        System.out.println("Order placed successfully.");
    }

    public void placeOrder(String address) {
        System.out.println("Order will be delivered to: " + address);
    }

    public void placeOrder(String address, String paymentMethod) {
        System.out.println("Delivery Address: " + address);
        System.out.println("Payment Method: " + paymentMethod);
    }

    public void viewOrders() {
        System.out.println("Displaying customer orders.");
    }

    // Method Overriding
    @Override
    public void displayDashboard() {
        System.out.println("Welcome " + getName());
        System.out.println("Customer Dashboard");
    }
}
