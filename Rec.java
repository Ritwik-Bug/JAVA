public class Rec {
    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(sumofnaturalnumber(9));
    }
public static int factorial(int n){
    // int result=1;

    // for(int i=1;i<=n;i++){
    //     result=result*i;
    //     }
    //     return result;

    // OR 
    if(n==0 || n==1){
        // TO stop 
        return 1;
    }
    return n*factorial(n-1);
}

public static int sumofnaturalnumber(int x){
    if(x==0 || x==1){
        // TO stop 
        return 1;
    }
    return x+sumofnaturalnumber(x-1);
}
 
}

