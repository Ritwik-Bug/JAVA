package Stat;

public class Pornstar {
    private String name;
    private int age;

    public static  int count=0;

    public Pornstar(){
        count++;
    }

    // static block
    static{
        System.out.println("HELLO");

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void getcount(){
       System.out.println(count);
    }
}
