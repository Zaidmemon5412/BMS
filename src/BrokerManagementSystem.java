import java.util.Scanner;

// Main class for the Broker Management System
class BrokerManagementSystem {
    static Broker[] brokers = new Broker[100];    // Array to store brokers
    static Client[] clients = new Client[100];    // Array to store clients
    static Property[] properties = new Property[100]; // Array to store properties
    static Dealing[] dealings = new Dealing[100]; // Array to store dealings
    static int brokerCount = 0;  // Counter for brokers
    static int clientCount = 0;  // Counter for clients
    static int propertyCount = 0; // Counter for properties
    static int dealingCount = 0; // Counter for dealings
    static Scanner scanner = new Scanner(System.in); // Scanner for user input

    // Static block to list out Java concepts used in the code
    static {
        System.out.println("Java Concepts Used in This Code:");
        System.out.println("1. Inheritance: Broker and Client classes inherit from Person.");
        System.out.println("2. Polymorphism: Overridden displayInfo() method in Broker and Client.");
        System.out.println("3. Encapsulation:  fields accessed via getters and setters.");
        System.out.println("4. Arrays: Used to store brokers, clients, properties, and dealings.");
        System.out.println("5. Static Variables and Methods: Shared data and utility methods.");
        System.out.println("6. Scanner Class: For user input.");
        System.out.println("7. String Manipulation: Formatting and validating input.");
        System.out.println("8. Control Structures: if-else, switch-case, and loops.");
        System.out.println("9. Object-Oriented Design: Classes and objects following OOP principles.");
        System.out.println("10. Validation Logic: Custom validation for IDs, phone numbers, etc.");
        System.out.println("11. Admin Password is = 5412 .");
        System.out.println("----------------------------------------");
    }

    // Main method to start the program
    public  static void main(String[] args) {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println(">>           Admin Login Required           <<");
        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        System.out.print("Enter Admin Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Admin Password: ");
        String password = scanner.nextLine();

        // Validate admin credentials
        if (!password.equals("5412")) {
            System.out.println("Invalid admin credentials. Exiting system.");
            scanner.close();
            return;
        }

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println(">>  Welcome to the Broker Management System!  <<");
        System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");

        // Main menu loop
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("            *** MAIN MENU ***             ");
            System.out.println("==========================================");
            System.out.println("   [1]  Manage Broker                    ");
            System.out.println("   [2]  Manage  Client                  ");
            System.out.println("   [3]  Manage Property             ");
            System.out.println("   [4]  Manage Dealing                ");
            System.out.println("   [5] Exit                               ");
            System.out.println("============================================");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    brokerManagement(); // Manage brokers
                    break;
                case 2:
                    clientManagement(); // Manage clients
                    break;
                case 3:
                    propertyManagement(); // Manage properties
                    break;
                case 4:
                    dealingManagement(); // Manage dealings
                    break;
                case 5:
                    System.out.println("Exiting the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to manage brokers
    static void brokerManagement() {
        while (true) {
            System.out.println("====================================");
            System.out.println("||       BROKER MANAGEMENT      ||");
            System.out.println("====================================");
            System.out.println(" [1]  Add Broker               ");
            System.out.println(" [2]  View All Brokers         ");
            System.out.println(" [3]  Delete Broker            ");
            System.out.println(" [4]  Back to Main Menu        ");
            System.out.println("====================================");
            System.out.print(" Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addBroker(); // Add a new broker
                    break;
                case 2:
                    viewAllBrokers(); // View all brokers
                    break;
                case 3:
                    deleteBroker(); // Delete a broker
                    break;
                case 4:
                    return; // Return to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to add a new broker
    static void addBroker() {
        String id;
        String contact;

        // Validate Broker ID (must start with 'BR')
        while (true) {
            System.out.print("Enter Broker ID (must start with 'BR'): ");
            id = scanner.nextLine().trim().toUpperCase();
            if (id.startsWith("BR")) {
                break;
            } else {
                System.out.println("Invalid Broker ID. It must start with 'BR'. Please try again.");
            }
        }

        System.out.print("Enter Broker Name: ");
        String name = scanner.nextLine();

        // Validate Broker Contact (must be 10 digits)
        while (true) {
            System.out.print("Enter Broker Contact (10 digits): ");
            contact = scanner.nextLine();
            if (isValidPhoneNumber(contact)) {
                break;
            } else {
                System.out.println("Invalid phone number. It must be 10 digits. Please try again.");
            }
        }

        // Add the broker to the brokers array
        brokers[brokerCount++] = new Broker(id, name, contact);
        System.out.println("Broker added successfully!");
    }

    // Method to view all brokers
    static void viewAllBrokers() {
        System.out.println("List of all brokers:");
        for (int i = 0; i < brokerCount; i++) {
            brokers[i].displayInfo();
        }
    }

    // Method to delete a broker
    static void deleteBroker() {
        System.out.print("Enter Broker ID to delete: ");
        String id = scanner.nextLine().trim().toUpperCase();
        for (int i = 0; i < brokerCount; i++) {
            if (brokers[i].getId().equals(id)) {
                brokers[i] = brokers[--brokerCount]; // Remove the broker
                brokers[brokerCount] = null; // Set the last element to null
                System.out.println("Broker deleted successfully!");
                return;
            }
        }
        System.out.println("Broker not found.");
    }


    // Method to manage clients
    static void clientManagement() {
        while (true) {
            System.out.println("====================================");
            System.out.println("||       CLIENT MANAGEMENT      ||");
            System.out.println("====================================");
            System.out.println(" [1]  Add Client               ");
            System.out.println(" [2]  View All Clients         ");
            System.out.println(" [3]  Delete Client            ");
            System.out.println(" [4]  Back to Main Menu        ");
            System.out.println("====================================");
            System.out.print(" Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addClient(); // Add a new client
                    break;
                case 2:
                    viewAllClients(); // View all clients
                    break;
                case 3:
                    deleteClient(); // Delete a client
                    break;
                case 4:
                    return; // Return to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to add a new client
    static void addClient() {
        String id;
        String contact;

        // Validate Client ID (must start with 'C')
        while (true) {
            System.out.print("Enter Client ID (must start with 'C'): ");
            id = scanner.nextLine().trim().toUpperCase();
            if (id.startsWith("C")) {
                break;
            } else {
                System.out.println("Invalid Client ID. It must start with 'C'. Please try again.");
            }
        }

        System.out.print("Enter Client Name: ");
        String name = scanner.nextLine().trim().toUpperCase();

        // Validate Client Contact (must be 10 digits)
        while (true) {
            System.out.print("Enter Client Contact (10 digits): ");
            contact = scanner.nextLine().trim();
            if (isValidPhoneNumber(contact)) {
                break;
            } else {
                System.out.println("Invalid phone number. It must be 10 digits. Please try again.");
            }
        }

        // Add the client to the clients array
        clients[clientCount++] = new Client(id, name, contact);
        System.out.println("Client added successfully!");
    }

    // Method to view all clients
    static void viewAllClients() {
        System.out.println("List of all clients:");
        for (int i = 0; i < clientCount; i++) {
            clients[i].displayInfo(); // Display client details
        }
    }

    // Method to delete a client
    static void deleteClient() {
        System.out.print("Enter Client ID to delete: ");
        String id = scanner.nextLine().trim().toUpperCase();
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId().equals(id)) {
                clients[i] = clients[--clientCount]; // Remove the client
                clients[clientCount] = null; // Set the last element to null
                System.out.println("Client deleted successfully!");
                return;
            }
        }
        System.out.println("Client not found.");
    }

    // Method to manage properties
    static void propertyManagement() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("||       PROPERTY MANAGEMENT     ||");
            System.out.println("====================================");
            System.out.println(" [1]  Add Property              ");
            System.out.println(" [2]  View All Properties       ");
            System.out.println(" [3]  Delete Property           ");
            System.out.println(" [4]  Back to Main Menu         ");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addProperty(); // Add a new property
                    break;
                case 2:
                    viewAllProperties(); // View all properties
                    break;
                case 3:
                    deleteProperty(); // Delete a property
                    break;
                case 4:
                    return; // Return to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to add a new property
    static void addProperty() {
        String id;

        // Validate Property ID (must start with 'P')
        while (true) {
            System.out.print("Enter Property ID (must start with 'P'): ");
            id = scanner.nextLine().trim().toUpperCase();
            if (id.startsWith("P")) {
                break;
            } else {
                System.out.println("Invalid Property ID. It must start with 'P'. Please try again.");
            }
        }

        System.out.print("Enter Property Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Property Location: ");
        String location = scanner.nextLine();
        System.out.print("Enter Property Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        // Validate Owner Client ID
        System.out.print("Enter Owner Client ID: ");
        String ownerId = scanner.nextLine().trim().toUpperCase();
        Client owner = getClientById(ownerId); // Fetch client by ID

        if (owner == null) {
            System.out.println("Invalid Owner Client ID. Property not added.");
            return;
        }

        // Add the property to the properties array
        properties[propertyCount++] = new Property(id, name, location, price, owner);
        System.out.println("Property added successfully!");
    }

    // Method to view all properties
    static void viewAllProperties() {
        System.out.println("List of all properties:");
        for (int i = 0; i < propertyCount; i++) {
            properties[i].displayInfo(); // Display property details
        }
    }

    // Method to delete a property
    static void deleteProperty() {
        System.out.print("Enter Property ID to delete: ");
        String id = scanner.nextLine().trim().toUpperCase();
        for (int i = 0; i < propertyCount; i++) {
            if (properties[i].getId().equals(id)) {
                properties[i] = properties[--propertyCount]; // Remove the property
                properties[propertyCount] = null; // Set the last element to null
                System.out.println("Property deleted successfully!");
                return;
            }
        }
        System.out.println("Property not found.");
    }

    // Method to manage dealings
    static void dealingManagement() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("||       DEALING MANAGEMENT    ||");
            System.out.println("====================================");
            System.out.println(" [1]  Add Dealing               ");
            System.out.println(" [2]  View All Dealings         ");
            System.out.println(" [3]  Delete Dealing            ");
            System.out.println(" [4]  Back to Main Menu         ");
            System.out.println("====================================");
            System.out.print(" Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addDealing(); // Add a new dealing
                    break;
                case 2:
                    viewAllDealings(); // View all dealings
                    break;
                case 3:
                    deleteDealing(); // Delete a dealing
                    break;
                case 4:
                    return; // Return to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Method to add a new dealing
    static void addDealing() {
        String id;

        // Validate Dealing ID (must start with 'D')
        while (true) {
            System.out.print("Enter Dealing ID (must start with 'D'): ");
            id = scanner.nextLine().trim().toUpperCase();
            if (id.startsWith("D")) {
                break;
            } else {
                System.out.println("Invalid Dealing ID. It must start with 'D'. Please try again.");
            }
        }

        // Check if brokers are available
        if (brokerCount == 0) {
            System.out.println("No brokers available. Please add brokers first.");
            return;
        }
        System.out.println("Available Brokers:");
        for (int i = 0; i < brokerCount; i++) {
            brokers[i].displayInfo(); // Display broker details
        }
        System.out.print("Enter Broker ID: ");
        String brokerId = scanner.nextLine().trim().toUpperCase();

        // Check if clients are available
        if (clientCount == 0) {
            System.out.println("No clients available. Please add clients first.");
            return;
        }
        System.out.println("Available Clients (Buyers):");
        for (int i = 0; i < clientCount; i++) {
            clients[i].displayInfo(); // Display client details
        }
        System.out.print("Enter Buyer ID: ");
        String buyerId = scanner.nextLine().trim().toUpperCase();

        System.out.println("Available Clients (Sellers):");
        for (int i = 0; i < clientCount; i++) {
            clients[i].displayInfo(); // Display client details
        }
        System.out.print("Enter Seller ID: ");
        String sellerId = scanner.nextLine().trim().toUpperCase();

        // Check if properties are available
        if (propertyCount == 0) {
            System.out.println("No properties available. Please add properties first.");
            return;
        }
        System.out.println("Available Properties:");
        for (int i = 0; i < propertyCount; i++) {
            properties[i].displayInfo(); // Display property details
        }
        System.out.print("Enter Property ID: ");
        String propertyId = scanner.nextLine().trim().toUpperCase();

        // Fetch broker, buyer, seller, and property by ID
        Broker broker = getBrokerById(brokerId);
        Client buyer = getClientById(buyerId);
        Client seller = getClientById(sellerId);
        Property property = getPropertyById(propertyId);

        // Validate fetched objects
        if (broker == null) {
            System.out.println("Invalid Broker ID. Dealing not added.");
            return;
        }
        if (buyer == null) {
            System.out.println("Invalid Buyer ID. Dealing not added.");
            return;
        }
        if (seller == null) {
            System.out.println("Invalid Seller ID. Dealing not added.");
            return;
        }
        if (property == null) {
            System.out.println("Invalid Property ID. Dealing not added.");
            return;
        }
        if (buyerId.equals(sellerId)) {
            System.out.println("Buyer and Seller cannot be the same person. Dealing not added.");
            return;
        }

        // Calculate broker charge and total amount
        double brokerCharge = 0.02 * property.getPrice(); // 2% of property price
        double totalAmount = property.getPrice() + brokerCharge;

        // Add the dealing to the dealings array
        dealings[dealingCount++] = new Dealing(id, broker, buyer, seller, property, brokerCharge, totalAmount);
        System.out.println("Dealing added successfully!");
    }

    // Method to view all dealings
    static void viewAllDealings() {
        System.out.println("List of all dealings:");
        for (int i = 0; i < dealingCount; i++) {
            dealings[i].displayInfo(); // Display dealing details
        }
    }

    // Method to delete a dealing
    static void deleteDealing() {
        System.out.print("Enter Dealing ID to delete: ");
        String id = scanner.nextLine().trim().toUpperCase();
        for (int i = 0; i < dealingCount; i++) {
            if (dealings[i].getId().equals(id)) {
                dealings[i] = dealings[--dealingCount]; // Remove the dealing
                dealings[dealingCount] = null; // Set the last element to null
                System.out.println("Dealing deleted successfully!");
                return;
            }
        }
        System.out.println("Dealing not found.");
    }

    // Method to fetch a broker by ID
    static Broker getBrokerById(String id) {
        for (int i = 0; i < brokerCount; i++) {
            if (brokers[i].getId().equals(id)) {
                return brokers[i];
            }
        }
        return null; // Return null if broker not found
    }

    // Method to fetch a client by ID
    static Client getClientById(String id) {
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId().equals(id)) {
                return clients[i];
            }
        }
        return null; // Return null if client not found
    }

    // Method to fetch a property by ID
    static Property getPropertyById(String id) {
        for (int i = 0; i < propertyCount; i++) {
            if (properties[i].getId().equals(id)) {
                return properties[i];
            }
        }
        return null; // Return null if property not found
    }

    // Method to validate a phone number (must be 10 digits)
    static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() != 10) {
            return false;
        }
        for (char c : phoneNumber.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}