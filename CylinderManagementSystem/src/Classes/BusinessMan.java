package Classes;

import java.util.LinkedList;

public class BusinessMan extends Person {
    private StockManagement stockManagement;
    private LinkedList<Customer> customers;

    public BusinessMan(String name, String phoneNumber) {
        super(name, phoneNumber);
        this.customers = new LinkedList<>();
    }

//    public BusinessMan(String name, int age, String address, String phoneNumber) {
//        super(name, age, address, phoneNumber);
//        this.customers = new LinkedList<>();
//    }

    public void processOrder(String customerName, int capacity, int numberOfCylinders) {
        stockManagement.deliverCylinders(customerName, capacity, numberOfCylinders);
    }

    public void addCustomers(Customer customer) {
        customers.add(customer);
    }

    public void setStockManagement(StockManagement stockManagement) {
        this.stockManagement = stockManagement;
    }

    public LinkedList<Customer> getCustomers() {
        return customers;
    }

    public void collectEmptyCylinders(String customerName, int capacity, int numberOfCylinders) {
        stockManagement.collectEmptyCylinders(customerName, capacity, numberOfCylinders);
    }

    @Override
    public String toString() {
        return "BusinessMan{} " + super.toString() + "\n";
    }
}

