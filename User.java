public abstract class User {

        private String userId;
        private String name;
        private String phoneNumber;
        private String address;

        // Constructor
        public User(String userId, String name,String phoneNumber, String address) {

            this.userId = userId;
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.address = address;
        }

        // Getter methods
        public String getUserId() {
            return userId;
        }

        public String getName() {
            return name;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getAddress() {
            return address;
        }

        // Common behaviors
        public void login() {
            System.out.println(name + " logged in.");
        }

        public void logout() {
            System.out.println(name + " logged out.");
        }

        // Abstract method
        public abstract void displayDashboard();
    }

