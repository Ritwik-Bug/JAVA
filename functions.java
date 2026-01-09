import java.util.Scanner;

public class functions {
    public static int getAverage(int a, int b, int c) {
        return (a + b + c) / 3;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int avg = getAverage(a, b, c);
        System.out.println("Average of three numbers: " + avg);
    }
}
