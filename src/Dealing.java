// Dealing class representing a property transaction
class Dealing {
    String id;           // Unique identifier for the dealing
    Broker broker;       // Broker involved in the dealing
    Client buyer;        // Buyer of the property
    Client seller;       // Seller of the property
    Property property;   // Property being transacted
    double brokerCharge; // Broker's commission
    double totalAmount;  // Total amount of the transaction

    // Constructor to initialize Dealing object
    Dealing(String id, Broker broker, Client buyer, Client seller, Property property, double brokerCharge, double totalAmount) {
        this.id = id;
        this.broker = broker;
        this.buyer = buyer;
        this.seller = seller;
        this.property = property;
        this.brokerCharge = brokerCharge;
        this.totalAmount = totalAmount;
    }

    // Getter methods
    String getId() {
        return id;
    }

    Broker getBroker() {
        return broker;
    }

    Client getBuyer() {
        return buyer;
    }

    Client getSeller() {
        return seller;
    }

    Property getProperty() {
        return property;
    }

    double getBrokerCharge() {
        return brokerCharge;
    }

    double getTotalAmount() {
        return totalAmount;
    }

    // Method to display dealing information
    void displayInfo() {
        System.out.println("Dealing ID: " + id);
        broker.displayInfo();    // Display broker details
        buyer.displayInfo();     // Display buyer details
        seller.displayInfo();    // Display seller details
        property.displayInfo();  // Display property details
        System.out.println("Broker Charge: " + brokerCharge);
        System.out.println("Total Amount: " + totalAmount);
    }
}
