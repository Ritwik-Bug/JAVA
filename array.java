
import java.util.*;

public class array{
    public static void main(String[] args) {
        // int ahhh[]=new int[5];

        //  int array[]={1,21,3666,43,45};
        //  int max=Integer.MIN_VALUE; 
        // sabse chota negative number

        // for(int i:array){
        //     if(i==3){
        //         System.out.println("Found");
        //     }
            // else{System.out.println("not found");}
            // System.out.println(i);

            // for(int i=0;i<array.length;i++){
            //     if(array[i]>max){
            //         max=array1[i];
            //     }
            // } System.out.println(max);

            // reverse
            //  for(int i=array.length-1;i>=0;i--){
            //  System.out.print(array[i]);
            //  }

            // SUM of array
            // int array[]={4,6,8,3,1,9};
            // int sum=0;
            // for(int i=0;i<array.length;i++){
            //     sum=sum+array[i];
            // } System.out.println(sum); 

            // 2D array
            // int[][] array={{3,4,5},{8,7,9}};
            // for(int i=0;i<array.length;i++){
            //     for(int j=0;j<array[i].length;j++){
            //         System.out.println(array[i][j]+" ");
            //     }
            //     System.out.println();
            // }


//             Scanner sc=new Scanner(System.in);
//             int size=sc.nextInt();
//             int number[]=new int[size];

//        for(int i=0;i<size;i++)
// {
//     number[i]=sc.nextInt();
// }       
//             for(int i=0;i<size;i++)
// {
//     System.out.print(number[i]+" ");
// }            

//  Scanner sc=new Scanner(System.in);
//  int n=sc.nextInt();
//  int m=sc.nextInt();

//  int array[][]=new int[n][m];

//  for(int i=0;i<n;i++){
//     for(int j=0;j<m;j++){
//         array[i][j]=sc.nextInt();
//     }
//  }
//  for(int i=0;i<n;i++){
//     for(int j=0;j<m;j++){
//         System.out.println(array[i][j]+" ");
//     }
//     System.out.println();
//  }
// int x=sc.nextInt();
// for(int i=0;i<n;i++){
//     for(int j=0;j<m;j++){
//         if(array[i][j]==x){
// System.out.println("Element found at ("+i+","+j+")");
//         }
        
//     }
//     System.out.println();
// }

ArrayList<Integer>list=new ArrayList<>();
list.add(0);
list.add(1);
list.add(5);
list.add(9);

list.get(2);

System.out.println(list);

list.add(1,4);
System.out.println(list);

Collections.sort(list);
System.out.println(list);

System.out.println(list.contains(9));
        }
    }
