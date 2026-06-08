public class Child extends Parent {

    public String childName;
    public int childAge;
    public String commonAddress;

    public Child(String name, int age){
       super(name, age, "Bangaloe");
        
        
    }

    public Child(String childName, int childAge, String commonAddress){
        super(childName, childAge, commonAddress);
    }

       

    
    
}
