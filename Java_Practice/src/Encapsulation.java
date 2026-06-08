public class Encapsulation{

    private String name;
    private int age;
    private String address;

    public Encapsulation(String name, int age, String address){
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    public String getAddress(){
        return address;
    }

    public String toString(){
        return "Name: " + name + "\nAge: " + age + "\nAddress: " + address;
    }
}