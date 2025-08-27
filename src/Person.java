// Base class representing a Person
class Person {
    String id;       // Unique identifier for the person
    String name;     // Name of the person
    String contact;  // Contact information of the person

    // Constructor to initialize Person object
    Person(String id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    // Getter methods
    String getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getContact() {
        return contact;
    }

    // Setter methods
    void setName(String name) {
        this.name = name;
    }

    void setContact(String contact) {
        this.contact = contact;
    }

    // Method to display person's information
    void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Contact: " + contact);
    }
}