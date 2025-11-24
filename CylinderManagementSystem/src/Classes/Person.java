package Classes;

public class Person {
    private final String name;
    private final int age;
    private final String address;
    private final String phoneNumber;

    // Constructor for minimum required info
    public Person(String name, String phoneNumber) {
        this(name, 0, "Not Provided", phoneNumber);
    }

    // Full constructor
    public Person(String name, int age, String address, String phoneNumber) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Address: " + address + ", Phone: " + phoneNumber + ")";
    }
}

