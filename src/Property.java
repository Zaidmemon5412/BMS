// Property class representing a real estate property
class Property {
    String id;       // Unique identifier for the property
    String name;     // Name of the property
    String location; // Location of the property
    double price;    // Price of the property
    Client owner;    // Owner of the property (Client object)

    // Constructor to initialize Property object
    Property(String id, String name, String location, double price, Client owner) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.price = price;
        this.owner = owner;
    }

    // Getter methods
    String getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getLocation() {
        return location;
    }

    double getPrice() {
        return price;
    }

    Client getOwner() {
        return owner;
    }

    // Setter methods
    void setName(String name) {
        this.name = name;
    }

    void setLocation(String location) {
        this.location = location;
    }

    void setPrice(double price) {
        this.price = price;
    }

    void setOwner(Client owner) {
        this.owner = owner;
    }

    // Method to display property information
    void displayInfo() {
        System.out.println("Property ID: " + id);
        System.out.println("Property Name: " + name);
        System.out.println("Property Location: " + location);
        System.out.println("Property Price: " + price);
        System.out.println("Property Owner: " + owner.getName() + " (ID: " + owner.getId() + ")");
    }
}