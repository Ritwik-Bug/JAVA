package innerclasses;

public class Learninner {

    class Toy {
        int price;
    }

    static class Underwear{
        int price;
    }

    public static void main(String[] args) {

        Learninner obj = new Learninner();
        Learninner.Toy t1 = obj.new Toy();
        t1.price = 11;

        Underwear Jockey=new Learninner.Underwear();
        Jockey.price=101;

        
        System.out.println("Underwear price: " + Jockey.price);
        System.out.println("Toy price: " + t1.price);
    }
}
