interface Rentable {
    void rent();
    void returnVehicle();
    void displayDetails();
}

class Bike implements Rentable {
    static String companyName = "ABC Rentals";

    String vehicleNumber;
    double rentPerDay;
    boolean available;

    Bike(String vehicleNumber, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public void rent() {
        available = false;
        System.out.println("Bike rented.");
    }

    public void returnVehicle() {
        available = true;
        System.out.println("Bike returned.");
    }

    public void displayDetails() {
        System.out.println("Bike No: " + vehicleNumber +
                ", Rent/Day: " + rentPerDay +
                ", Available: " + available);
    }
}

class Car implements Rentable {
    static String companyName = "ABC Rentals";

    String vehicleNumber;
    double rentPerDay;
    boolean available;

    Car(String vehicleNumber, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public void rent() {
        available = false;
        System.out.println("Car rented.");
    }

    public void returnVehicle() {
        available = true;
        System.out.println("Car returned.");
    }

    public void displayDetails() {
        System.out.println("Car No: " + vehicleNumber +
                ", Rent/Day: " + rentPerDay +
                ", Available: " + available);
    }
}

class Van implements Rentable {
    static String companyName = "ABC Rentals";

    String vehicleNumber;
    double rentPerDay;
    boolean available;

    Van(String vehicleNumber, double rentPerDay) {
        this.vehicleNumber = vehicleNumber;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public void rent() {
        available = false;
        System.out.println("Van rented.");
    }

    public void returnVehicle() {
        available = true;
        System.out.println("Van returned.");
    }

    public void displayDetails() {
        System.out.println("Van No: " + vehicleNumber +
                ", Rent/Day: " + rentPerDay +
                ", Available: " + available);
    }
}

public class Q11 {
    public static void main(String[] args) {
        Rentable r = new Car("TN01AB1234", 1500);

        r.displayDetails();
        r.rent();
        r.displayDetails();
        r.returnVehicle();
    }
}