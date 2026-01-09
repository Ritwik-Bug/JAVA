
public class zero {
 public static void main(String[] args){

    // System.out.println("Hello world");

    // VARIABLES
    // String name = "Ritwik";
    // String friend = "Ri";
    // String name3= name+" "+friend;

    // int age=21;

    // // STRINGS
    // // CONCATENATE
    // System.out.println(name3);

    // // CHARACTER AT
    // // char f=name.charAt(3);
    // // System.out.println(f);
    // // OR
    // System.out.println(name.charAt(4));

    // // REPLACE
    // String ahh=name.replace('t','f');
    // System.out.println(ahh);

    // ARRAY
//     int[] array = {3, 1, 9};
//   System.out.println(array.length);
// //   System.out.println(Arrays.toString(array));

//   Arrays.sort(array);
// //   System.out.println(array[0]);
//   System.out.println(Arrays.toString(array));

// 2D
// int array[][]={{3,8,5},{65,8,2}};

// for (int i = 0; i < array.length; i++) {
//     for (int j = 0; j < array[i].length; j++) {
//         System.out.print(array[i][j] + " ");
//     }
//     System.out.println(); // new line after each row
// }

// System.out.println((int)(Math.random()*10));

// TAKE INPUT 

// Scanner sc = new Scanner(System.in);

// System.out.println("Input your name: ");

// // int age = sc.nextInt();
// // float age=sc.nextFloat();
// // String name= sc.next(); To display only first word
// String name=sc.nextLine();
// System.out.println(name);



int n=2;
boolean found=false;
while(n<81){
if(n*n==81){
    System.out.println(n);
    found=true;
    break;
}
n++;
}
if(!found){
    System.out.println("Not found");
}
 }
}
