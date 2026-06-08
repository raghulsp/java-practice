package OOPS.Inheritance;

public class Truck extends Vehicle {

    private double payloadTons;

    public Truck(String brand, int year, double payloadTons) {
        super(brand, year);
        this.payloadTons = payloadTons;
    }

    public void loadCargo() {
        System.out.println(getBrand() + " truck loading " + payloadTons + " tons.");
    }

    @Override
    public String toString() {
        return "Truck[brand=" + getBrand() + ", year=" + getYear() + ", payload=" + payloadTons + "t]";
    }
}
