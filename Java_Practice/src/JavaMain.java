public class JavaMain {

    public static void main(String[] args) {
        /* Encapsulation encapsulation = new Encapsulation("Raghu", 12, "Bangalore");

        System.out.println(encapsulation); */

        Child parent = new Child("Triaksh", 8);
        System.out.println(parent.getName() + parent.getAge() + parent.getAddress());
    }

}
