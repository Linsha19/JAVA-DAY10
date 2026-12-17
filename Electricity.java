
class Consumer {
    int consumerNumber;
    double unitsConsumed;

    // Common electricity rate
    static double pricePerUnit = 5.50;

    // Constructor
    Consumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    // Calculate bill for a consumer
    double calculateBill() {
        return unitsConsumed * pricePerUnit;
    }

    // Static method to calculate bill without object
    static double calculateBillForUnits(double units) {
        return units * pricePerUnit;
    }

    // Static method to update electricity rate
    static void updateRate(double newRate) {
        pricePerUnit = newRate;
    }

    // Display consumer details
    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Bill Amount: Rs. " + calculateBill());
        System.out.println();
    }
}

public class Electricity {
    public static void main(String[] args) {

        // Creating consumer objects
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Initial Electricity Rate: Rs. "
                           + Consumer.pricePerUnit);

        System.out.println("\n--- Bills Before Rate Revision ---");

        c1.display();
        c2.display();
        c3.display();

        // Calculate bill without creating object
        System.out.println("Bill for 250 units: Rs. "
                + Consumer.calculateBillForUnits(250));

        // Updating electricity rate
        Consumer.updateRate(7.00);

        System.out.println("\nUpdated Electricity Rate: Rs. "
                           + Consumer.pricePerUnit);

        System.out.println("\n--- Bills After Rate Revision ---");

        c1.display();
        c2.display();
        c3.display();

        // Static method after rate revision
        System.out.println("Bill for 250 units: Rs. "
                + Consumer.calculateBillForUnits(250));
    }
}
