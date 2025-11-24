package Classes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Stock {
    private ArrayList<Cylinder> cylinders;
    private int cylinderCounter;
    private Person person;

    public Stock(int numberOfCylinders, Person person) {
        this.cylinders = new ArrayList<>(numberOfCylinders);
        this.person = person;
    }

    public ArrayList<Cylinder> getCylinders() {
        return cylinders;
    }

    public Person getPerson() {
        return person;
    }

    public void printStockSize() {
        System.out.println(cylinders.size());
    }

    public void initializeStock(int capacity, double rate, int numberOfCylinders) {
        for (int i = 0; i < numberOfCylinders; i++) {
            cylinders.add(new Cylinder(capacity, "Filled", rate));
            cylinderCounter++;
        }
    }

    public void initializeStock(int capacity, int numberOfCylinders) {
        for (int i = 0; i < numberOfCylinders; i++) {
            cylinders.add(new Cylinder(capacity, "Filled"));
            cylinderCounter++;
        }
    }

    public void deliver(Stock mainStock, int capacity, int numberOfCylinders) {
        Iterator<Cylinder> iterator = mainStock.getCylinders().iterator();
        int counter = 1;
        while (iterator.hasNext()) {
            Cylinder c = iterator.next();
            if (c.getCapacity() == capacity && c.getStatus().equalsIgnoreCase("Filled")) {
                iterator.remove();
                mainStock.cylinderCounter--;
                cylinderCounter++;
                cylinders.add(new Cylinder(capacity, "Filled"));
                if (counter == numberOfCylinders) break;
                counter++;
            }
        }
    }

    public void empty(Stock mainStock, int capacity, int numberOfCylinders) {
        Iterator<Cylinder> iterator = cylinders.iterator();
        int counter = 0;
        while (iterator.hasNext()) {
            Cylinder c = iterator.next();
            if (c.getCapacity() == capacity) {
                iterator.remove();
                cylinderCounter--;
                mainStock.cylinderCounter++;
                mainStock.getCylinders().add(new Cylinder(capacity, "Empty"));
                counter++;
                if (counter == numberOfCylinders) break;
            }
        }
    }

    @Override
    public String toString() {
        Map<String, Integer> summaryMap = new HashMap<>();
        for (Cylinder c : cylinders) {
            String key = c.getCapacity() + "L - " + c.getStatus();
            summaryMap.put(key, summaryMap.getOrDefault(key, 0) + 1);
        }

        StringBuilder summary = new StringBuilder();
        summary.append("\nStock owned by: ").append(person.getName()).append("\n");

        if (summaryMap.isEmpty()) {
            summary.append("No cylinders in stock.\n");
        } else {
            for (Map.Entry<String, Integer> entry : summaryMap.entrySet()) {
                summary.append("• ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
        }

        return summary.toString();
    }
}

