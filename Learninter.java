public class Learninter{
    public static void main(String[] args) {
        Monkey M1=new Monkey();
        M1.eats();
        M1.walks();
    }
}

interface Human{
    public void walks();
}

interface Animal{
    // Interface k ander by default methods are abstract

    public  void eats(); 
}

class Monkey implements Animal,Human {

    @Override
    public void eats() {
        System.out.println("eatssssssss");
    }
    
    @Override
    public void walks() {
        System.out.println("chalra h");
    }   
}