class Calculator{
    public int add(int a,int b){
        return a+b;
    }

    public int add(int a,int b, int c){
        return a+b+c;
    }
    public double add(double a,double b){
        return a+b;
    }

}
public class Clac {
    // COMPILE TIME POLY
    public static void main(String[] args) {
        Calculator C1=new Calculator();
            System.out.println(C1.add(5, 9));
        
    }
    
    
}
