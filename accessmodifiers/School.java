package accessmodifiers;

public class School {
    
   public String name;
   public int age;
    public int id;

    // By using static keyword without creating an object we can call
    //  the function directly from the class
    public static String sayHello(){
        return "hellooo";
    }
}
