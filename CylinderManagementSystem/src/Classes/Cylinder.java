package Classes;

public class Cylinder {
    private String company;
    private int capacity;
    private String status;
    private boolean isCommercial;
    private double rate;

    public Cylinder(int capacity, String status) {
        this(capacity, status, (capacity == 15) ? 1370 : (capacity == 17) ? 1530 : 2010);
    }

    public Cylinder(int capacity, String status, double rate) {
        this("Super Gas", capacity, status, rate);
    }

    public Cylinder(String company, int capacity, String status, double rate) {
        this.company = company;
        this.capacity = capacity;
        this.status = status;
        isCommercial = capacity > 15;
        this.rate = rate;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }

    public static Cylinder createCylinder(int capacity, String status, double rate) {
        return new Cylinder(capacity, status, rate);
    }

    @Override
    public String toString() {
        return "\nCylinder{" +
                "company='" + company + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                ", isCommercial=" + isCommercial +
                ", rate=" + rate +
                '}';
    }
}

