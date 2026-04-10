public class Main {
    public static void main(String[] args) {
        Animal a = new Dog(); // Animal reference, Dog object
        a.type(); // "I am Animal" ❗
    } // Dog's type() completely ignored
}