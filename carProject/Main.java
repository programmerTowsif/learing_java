
 class Car {

    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    // constructor 
    public Car(String carId, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }
    public String getCarId(){
        return carId;
    }
    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    public double calculatePrice(double rentalDays){
        return basePricePerDay *rentalDays;
    }
  public boolean isAvailable(){
    return isAvailable;
  }
  public void rent(){
    isAvailable = false;
  }
  public void returnCar(){
    isAvailable = true;
  }
    public void display() {
        System.out.println("name" + brand);
    }
}

class Customer {
  private String customerId;
  private String name;
  public Customer(String customerId,String name){
    this.customerId = customerId;
    this.name = name;
  }
  public  String getCustomerId() {
    return customerId;
  }

   public String getName() {
    return name;
  }

}

class Rental {
};

class RentalSystem {
};

public class Main {

    public static void main(String[] args) {
        Car c1 = new Car("abd", "66 ", "dkjf", 23.2);
        c1.display();
    }
}
