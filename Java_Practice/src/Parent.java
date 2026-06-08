public class Parent {
    
    private String name;
    private int age;
    private String address;

    public Parent(){
        this.address = "Bangalore";
    };

    public Parent(String name, int age, String address){
        this.name = name;
        this.age = age;
        this.address = address;
    }

     public Parent(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public String getAddress(){
        return address;
    }

    public int getAge(){
        return age;
    }
}
