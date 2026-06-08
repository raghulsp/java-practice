package OOPS.Inheritance;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
    }

    public void honk() {
        System.out.println(getBrand() + " goes beep beep!");
    }

    @Override
    public String toString() {
        return "Car[brand=" + getBrand() + ", year=" + getYear() + ", doors=" + numberOfDoors + "]";
    }
}
