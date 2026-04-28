class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Bike extends Vehicle {
    Bike(String brand, int speed) {
        super(brand, speed);
    }

    void displayInfo() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Bike Speed: " + speed);
    }
}

class Car extends Vehicle {
    Car(String brand, int speed) {
        super(brand, speed);
    }

    void displayInfo() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Speed: " + speed);
    }
}

public class VMS {
    public static void main(String[] args) {
        Bike b = new Bike("Honda", 120);
        Car c = new Car("Toyota", 180);

        b.displayInfo();
        c.displayInfo();
    }
}
