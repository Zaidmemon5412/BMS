// Broker class inheriting from Person
class Broker extends Person {
    // Constructor to initialize Broker object
    Broker(String id, String name, String contact) {
        super(id, name, contact); // Call the parent class constructor
    }

    // Override displayInfo() to show broker-specific information
    void displayInfo() {
        System.out.println("Broker ID: " + getId());
        System.out.println("Broker Name: " + getName());
        System.out.println("Broker Contact: " + getContact());
    }
}

// Client class inheriting from Person
class Client extends Person {
    // Constructor to initialize Client object
    Client(String id, String name, String contact) {
        super(id, name, contact); // Call the parent class constructor
    }

    // Override displayInfo() to show client-specific information
    void displayInfo() {
        System.out.println("Client ID: " + getId());
        System.out.println("Client Name: " + getName());
        System.out.println("Client Contact: " + getContact());
    }
}
