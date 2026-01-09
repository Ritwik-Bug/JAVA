public class patterns {
    public static void main(String[] args) {
    // 1
    // 10
    // 100
    // 1000
    // 10000
    // 100000
    // for(int i=1;i<=100000;i=i * 10){
    //     System.out.println(i);
    // }

//     *
//     **
//     ***
//     ****
//     *****
//     ******
// for(int i=0;i<6;i++){
//     for(int j=0;j<=i;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }

        // *****
        // *****
        // *****
        // *****
        // *****
    //     for(int i=1;i<=5;i++){
    //     System.out.println("*****");
    // }

    // *****
    // ****
    // ***
    // **
    // *
    // for(int i=1;i<=5;i++){
    //     for(int j=5;j>=i;j--){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }

        // 1
        // 2 2
        // 3 3 3
        // 4 4 4 4
        // for(int i=1;i<=4;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(i);
        //     }
        //     System.out.println();
        // }

        // 1
        // 1 2
        // 1 2 3
        // 1 2 3 4
        // 1 2 3 4 5
        // for(int i=1;i<=4;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // *
        // * *
        // * * *
        // * * * * 
        // * * * * *
        // * * * *
        // * * *
        // * * 
        // * 
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        for(int i=n-1;i>=1;i--){
for(int j=1;j<=i;j++){
    System.out.print("* ");
}System.out.println();
        }

        // *****
    //     *   *
    //     *   *
    //     *****
    // int n=4;
    // int m=5;
    // for(int i=1;i<=n;i++){
    //     for(int j=1;j<=m;j++){
    //         if(i==1||j==1||i==n||j==m){
    //             System.out.print("*");
    //         }else
    //         {System.out.print(" ");}

    //     }System.out.println();
    // }

    //     *
    //    **
    //   ***
    //  ****
    // int n=4;
    // for(int i=1;i<=n;i++){
    //     for(int j=1;j<=n-i;j++){
    //         System.out.print(" ");
    //     }for(int k=1;k<=i;k++){
    //         System.out.print("*");
    //     }
    //     System.out.println();  
    // }

    // 12345
    // 1234
    // 123
    // 12
    // 1
    // int n=5;
    // for(int i=1;i<=n;i++){
    //     for(int j=1;j<=n-i+1;j++){
    //         System.out.print(j);
    //     }
    //     System.out.println();
    // }

    // FLOYDS triangle
    // int n=5;
    // int count=0;
    // for(int i=1;i<=n;i++){
    //     for(int j=1;j<=i;j++){
    //          count=count+1;
    //          System.out.print(count);
    //     }
    //     System.out.println(" ");
    // }

    // 1
    // 01
    // 101
    // 0101
    // 10101
    //  int n=5;
    
    // for(int i=1;i<=n;i++){
    //     for(int j=1;j<=i;j++){
    //         int sum=i+j;
    //         if(sum % 2==0 ){
    //             System.out.print("1");
    //         }
    //         else{System.out.print("0");}
    //     }
    //     System.out.println(" ");
    // }
    
    // BUTTERFLY
// int n=4;
//     for(int i=1;i<=n;i++){
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//     int spaces=2*(n-i);
//     for(int j=1;j<=spaces;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
//     // lower half
//     for(int i=n;i>=1;i--){
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//     int spaces=2*(n-i);
//     for(int j=1;j<=spaces;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }

//      Rhombuss
// int n=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=5;j++){
//             System.out.print("*");
//         }
//         System.out.println();
// }
}
    }