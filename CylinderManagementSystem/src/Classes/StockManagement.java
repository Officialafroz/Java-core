package Classes;

import java.util.LinkedList;

public class StockManagement {
    private Stock mainStock;
    private LinkedList<Stock> customerStocks;

    public StockManagement(Stock mainStock) {
        this.mainStock = mainStock;
        this.customerStocks = new LinkedList<>();
    }

    public void deliverCylinders(String customerName, int capacity, int numberOfCylinders) {
        for (Stock s : customerStocks) {
            if (s.getPerson().getName().equalsIgnoreCase(customerName)) {
                s.deliver(mainStock, capacity, numberOfCylinders);
                return;
            }
        }
    }

    public void collectEmptyCylinders(String customerName, int capacity, int numberOfCylinders) {
        for (Stock s : customerStocks) {
            if (s.getPerson().getName().equalsIgnoreCase(customerName)) {
                s.empty(mainStock, capacity, numberOfCylinders);
                return;
            }
        }
    }

    public Stock getMainStock() {
        return mainStock;
    }

    public LinkedList<Stock> getCustomerStocks() {
        return customerStocks;
    }

    public void addCustomerStock(Stock stock) {
        customerStocks.add(stock);
    }

    @Override
    public String toString() {
        return "StockManagement{" +
                "mainStock=" + mainStock +
                ", \ncustomerStocks=" + customerStocks +
                '}';
    }
}

