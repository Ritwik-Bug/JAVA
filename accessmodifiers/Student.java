package accessmodifiers;
import accessmodifiers.School;

public class Student  {
    public static void main(String[] args) {
    School std1=new School();
    std1.name="Suaaar";
    System.out.println(std1.name);

    
    School.sayHello();
    }   
        }
