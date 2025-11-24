package Classes;

public class Customer extends Person {
    public Customer(String name, String phoneNumber) {
        super(name, phoneNumber);
    }

    public Customer(String name, int age, String address, String phoneNumber) {
        super(name, age, address, phoneNumber);
    }

    public void placeOrder(BusinessMan businessMan, int capacity, int numberOfCylinders) {
        businessMan.processOrder(this.getName(), capacity, numberOfCylinders);
    }

    public void returnCylinders(BusinessMan businessMan, int capacity, int numberOfCylinders) {
        businessMan.collectEmptyCylinders(this.getName(), capacity, numberOfCylinders);
    }

    public static Customer createCustomer(String name, String phoneNumber) {
        return new Customer(name, phoneNumber);
    }

    @Override
    public String toString() {
        return "Customer{" + super.toString() + "}\n";
    }
}

