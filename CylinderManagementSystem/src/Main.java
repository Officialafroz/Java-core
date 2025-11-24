import Classes.BusinessMan;
import Classes.Stock;
import Classes.StockManagement;
import Classes.Customer;

public class Main {
    public static void main(String[] args) {
        BusinessMan businessMan = new BusinessMan("Sam", "9842243423");
        System.out.println("Business setup initialized for " + businessMan.getName());

        Stock businessStock = new Stock(100, businessMan);
        businessStock.initializeStock(15, 40);
        businessStock.initializeStock(21, 30);
        businessStock.initializeStock(17, 30);
        System.out.println("Business stock initialized.");

        StockManagement management = new StockManagement(businessStock);
        businessMan.setStockManagement(management);
        registerInitialCustomers(businessMan);

        Customer afroz = registerCustomer(management, businessMan, "Afroz", 5);
        System.out.println("\n[Afroz places an order for 5 cylinders of 15L]");
        afroz.placeOrder(businessMan, 15, 5);

        System.out.println("[Afroz returns 5 cylinders of 15L]");
        afroz.returnCylinders(businessMan, 15, 5);

        Customer jay = registerCustomer(management, businessMan, "JAY", 5);
        System.out.println("\n[JAY is registered and ready for transactions]");

        System.out.println("\n--- Final Stock Summary ---");
        System.out.println(management);
    }

    public static void registerInitialCustomers(BusinessMan businessMan) {
        System.out.println("Registering initial customers...");
        businessMan.addCustomers(Customer.createCustomer("Afroz", "9542354345"));
        businessMan.addCustomers(Customer.createCustomer("JAY", "9542354345"));
        System.out.println("Initial customers registered.");
    }

    public static Customer registerCustomer(
            StockManagement management,
            BusinessMan businessMan,
            String name,
            int numberOFCylinders
    ) {
        for (Customer c : businessMan.getCustomers()) {
            if (c.getName().equalsIgnoreCase(name)) {
                Stock stock = new Stock(numberOFCylinders, c);
                management.addCustomerStock(stock);
                System.out.println(name + " added to stock management with " + numberOFCylinders + " cylinder capacity.");
                return c;
            }
        }
        System.out.println("Customer " + name + " not found.");
        return null;
    }
}

