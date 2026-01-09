// interafce is basically giving a path or design 
// will only show the methods will not implement them

interface A{
    
    // variables are by default finale and static
    int age=44;  
    String name="AHHH";
    void show();
    void config();
}

// when we write implements it is necessary to mention both the methods
// if we fail to define all the methods class becomes abstract
class B implements A{
    public void show(){
        System.out.println("In a show");
    }

    public void config(){
        System.out.println("in config");
    }

}

public class interf {
    public static void main(String[] args) {
        A obj;
        obj=new B();
        obj.config(); 
        obj.show();

        System.out.println(A.age);
    }
}
