public class Recursion {
    public static void main(String[] args) {
        // print1(1);
        // System.out.println(fibo(4));
        // int[] arr={1,3,6,8,123,533,6544,7777};
        // int target=533;
        // System.out.println(search(arr, target, 0, arr.length-1));

        // Rit(1);
        // System.out.println(Factorial(5));
// System.out.println(digits(534));
// System.out.println(reverse(3456));
// System.out.println(count(30709000));
// sorted(arr);
// int arr[]={5,6,7,1,4,7};
// System.out.println(Linear(arr, 4, 0));
// System.out.println(findindex(arr, 4, 0));

// Print(1, 0, 5);

// String str="abcd";
// reverse(str, str.length()-1);

String str="abxdwxxe";
move(str, 0, 0, " ");
    }

    // static void print1(int n){
    //     if(n==5){
    //         return;
    //     }
    //     System.out.println(n);
    //     print1(n+1);
    // }

    // static int fibo(int x){
    //     if(x<2){
    //         return x;
    //     }
    //     return fibo(x-1)+fibo(x-2);
    // }

    // static int search(int arr[],int target,int s,int e){
    //     if(s>e){
    //         return -1;
    //     }
    //      int m=s+(e-s)/2;
    //      if(arr[m]==target){
    //         return m;
    //      }
    //      if(target<arr[m]){
    //         return search(arr,target,s,e=m-1);
    //      }
    //      return search(arr, target, s=m+1, e);
    //     }

        //  static void  Rit(int q){
        //     if (q==5){
        //         return;
        //     }
        //     System.out.println(q);
        //     Rit(q+1);
        //  }
    
        // FACTORIAL
        // static int  Factorial(int r){
        //     if(r<=1){
        //         return r;
        //     }
        //         return r*Factorial(r-1); 
        // }

        // Sum of digits
        // 123=1+2+3
        // static int digits(int u){
        //     if(u==0){
        //         return 0;
        //     }
        //     int t=u%10;
        //     return t+digits(u/10);
        // }

        // Reverse a number
    //     static int reverse(int p){
    //         int n=p;
    //         int rev=0;
    //         while(n>0){
    //         int rem=n%10;
    //      rev=rev*10+rem;
    //      n/=10;
    // }
    // return rev;
        // }

        // Count zero's
        // static int count(int x){
        //     int ans=0;
        //     while(x>0){
        //         int rem=x%10;
        //         if(rem==0){
        //             ans++;
        //         }
        //         x/=10;
        //     }
        //     return ans;
        // }

        // FInd whether the array is sorted or not using recursion
        // static void sorted(int[] arr){
        //     for(int i=0;i<arr.length-1;i++){
        //         if(arr[i]>arr[i+1]){
        //             System.out.println("not sorted");
        //             return;
        //         }
        //     }
        //      System.out.println("sorted");}

        // Linear
//         static boolean Linear(int[] arr,int target,int index){
//             if(index==arr.length){
//                 return false;
//             }
//             return(arr[index]==target || Linear(arr, target, index+1));
//         }

//         static int findindex(int[]  arr,int target,int index){
//               if(index==arr.length){
//                 return -1;
//             }
//             if(arr[index]==target){
//                 return index;
//             }
//             else{
//  return(findindex(arr, target, index+1)) ;
//             }

// public static void Print(int i,int sum,int n){
//     if(i==n){
//         sum+=i;
//         System.out.println(sum);
//         return;
//     }
//     sum+=i;
//     Print(i+1,sum,n);
// }

// REVERSE a string
// public static void reverse(String str,int index){
//     if(index==0){
//         System.out.print(str.charAt(index));
//         return;
//     }
//     System.out.print(str.charAt(index));
//     reverse(str, index-1);
// }  

// Move all x at the end

public static void move(String str,int count,int index,String newString){
    // base condition
    if(index==str.length()){
        for(int i=0;i<count;i++){
            newString+='x';
        }
        System.out.print(newString);
        return;
    }

    if(str.charAt(index)=='x'){
        count++;
    }else{
        newString+=str.charAt(index);
    }
    move(str, count, index+1, newString);
}
    }