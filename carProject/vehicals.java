// demo // main classs ------

abstract class Vehicle {

    protected String brand;
    protected int year;
    protected double speed;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.speed = 0.0;
    }

    // common behavior for all vehicles
    public void start() {
        System.out.println(brand + " " + getVehicleType() + " is starting ...");

    }

    public void stop() {
        speed = 0.0;
        System.out.println(speed + " is stoped ...");
    }

    public void accelerate(double increment) {
        speed += increment;
        System.out.println(brand + " is accelerating -> current speed: " + speed + " km/h");
    }

    public abstract String getVehicleType();

    public void honk() {
        System.out.println("Beep beep!");
    }
    // final mathod - cannot overridden

    public final int getAge() {
        return java.time.Year.now().getValue() - year;

    }

    @Override
    public String toString() {
        return getVehicleType() + " -> " + brand + " (" + year + ") | Age: " + getAge() + " years";
    }

}
// child class 1 

class Car extends Vehicle {

    private int numberOfDoors;
    private boolean convertible;

    public Car(String brand, int year, int numberOfDoors, boolean convertible) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
        this.convertible = convertible;
    }
    // overriding abstract method 

    @Override
    public String getVehicleType() {
        return "Car";
    }

    // overrindding parent method (polymorphism example)
    @Override
    public void honk() {
        System.out.println("Honk honk! I'm a fancy " + brand + "!");
    }

    public void openRoof() {
        if (convertible) {
            System.out.println("Roof opened enjoy the breeze");
        } else {
            System.out.println("This " + brand + " is not convertible");
        }
    }
}

// child class 2 
class Motorcycle extends Vehicle {

    private boolean hassSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hassSidecar = hassSidecar;

    }

    @Override
    public String getVehicleType() {
        return "Motorcyle";
    }

    @Override
    public void honk() {
        System.out.println("Vroom vroom! *loud exhaust sound*");
    }

    public void doWheelie() {
        System.out.println(brand + " is doing a wheelie!!");
    }

}

// child class 3 (most differnt behavior)
class Bicycle extends Vehicle {

    private int gears;

    public Bicycle(String brand, int year, int gears) {
        super(brand, year);
        this.gears = gears;
    }

    @Override
    public String getVehicleType() {
        return "Bicycle";
    }

    // bicycle has very diferent acceleration
    @Override
    public void accelerate(double increment) {
        if (increment > 5) {
            System.out.println("You can't accelerate a bicycle that fast! Try pedaling harder.");
        } else {
            speed += increment;
            System.out.println("Pedaling... current speed: " + speed + " km/h");

        }
    }

    @Override
    public void honk() {
        System.out.println("Ring ring comming trough ...");
    }

}

public class vehicals {

    public static void main(String[] arg) {
        Vehicle[] v = new Vehicle[3];
        v[0] = new Car("Toyta ", 2001, 4, false);
        v[1] = new Motorcycle("hero", 2004, true);
        v[2] = new Bicycle("Duronto", 2020, 4);
        for (Vehicle i : v) {
            i.start();
            i.accelerate(10);
            System.out.println(i);
            if (i instanceof Car) {
                ((Car) i).openRoof();
            } else if (i instanceof Motorcycle) {
                ((Motorcycle) i).doWheelie();
            }
            i.stop();
        }
    }
}
