package OOPS.Inheritance;

public class Vehicle {

    private String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year  = year;
    }

    public void startEngine() {
        System.out.println(brand + " engine started.");
    }

    public String getBrand() { return brand; }
    public int getYear()     { return year; }

    @Override
    public String toString() {
        return "Vehicle[brand=" + brand + ", year=" + year + "]";
    }
}
