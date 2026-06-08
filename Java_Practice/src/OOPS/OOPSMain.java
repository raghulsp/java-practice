package OOPS;

import OOPS.Abstraction.EmailNotification;
import OOPS.Abstraction.Notification;
import OOPS.Abstraction.SmsNotification;
import OOPS.Encapsulation.BankAccount;
import OOPS.Inheritance.Car;
import OOPS.Inheritance.Truck;
import OOPS.Polymorphism.Circle;
import OOPS.Polymorphism.Rectangle;
import OOPS.Polymorphism.Shape;

public class OOPSMain {

    public static void main(String[] args) {

        System.out.println("=== Encapsulation ===");
        BankAccount account = new BankAccount("Raghu", 1000);
        account.deposit(500);
        account.withdraw(200);
        System.out.println(account);

        System.out.println("\n=== Inheritance ===");
        Car car = new Car("Toyota", 2022, 4);
        Truck truck = new Truck("Volvo", 2020, 10.5);
        car.startEngine();
        car.honk();
        truck.startEngine();
        truck.loadCargo();

        System.out.println("\n=== Polymorphism ===");
        Shape[] shapes = { new Circle(5), new Rectangle(4, 6) };
        for (Shape shape : shapes) {
            shape.printArea();
        }

        System.out.println("\n=== Abstraction ===");
        Notification email = new EmailNotification("Hello!", "raghu@example.com");
        Notification sms   = new SmsNotification("Hello!", "+91-9999999999");
        email.send();
        sms.send();
    }
}
