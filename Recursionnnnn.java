
import java.util.*;

public class Recursionnnnn {
    public static void main(String[] args){
        // black(1);

        // System.out.println(fibo(7));
        // int[] arr={1,2,5,8,13,66,99};
        // System.out.println(search(arr, 0, arr.length-1, 66));

        // System.out.println(fact(5));

//         System.out.println(add(1234));
// System.out.println(product(1234));

// reverse(3452);
// System.out.println(sum);

// int[] array={1,3,5,6,8,5};
// System.out.println(Linear(5, array, 0));
// Findindex(5, array, 0);
// System.out.println(list);
// System.out.println(fun(array, 8, 0, new ArrayList<>()));

// int[] arr={5,6,7,8,9,1,2,3};
// System.out.println(binary(arr, 1, 0, arr.length-1));

// pattern(4, 0);
// pattern1(4, 0);

// int[] arr={4,3,2,5};
// bubble(arr, arr.length-1, 0);
// System.out.println(Arrays.toString(arr));


// String str="abcdac";
// System.out.println(skip(str, 0));


// StringBuilder newStr=new StringBuilder();
// String old="abcdacbd";

// skipchar(old, newStr, 0);
// System.out.println(newStr);

String rit="abcbdadass";
// String result=removeA(rit);
System.out.println(removeA(rit));

System.out.println(removeapple("sfhfappledsg"));

subseq(" ", "abc");

ArrayList<String> list=new ArrayList<>();
subarr("", "adcf", list);
System.out.println(list);

// int[] arr={1,2,3};

//         List<List<Integer>> ans = new ArrayList<>();
//         ans.add(new ArrayList<>());  // Start with the empty subset
// subset(arr, ans);
//         System.out.println(ans);

    }   
    
//      static void black(int n){
//         if(n==5){
//             return;
//         }

// System.out.println("Hello");
// black(n+1);
//     }

//     static int fibo(int x){
//         if(x<2){
//             return x;
//         }
//         return fibo(x-1)+fibo(x-2);
//     }

// static int search(int[] arr,int start,int end,int target){
//     if(start>end){
//         return -1;
//     }
//     int mid=start+(end-start)/2;

//     if(arr[mid]==target){
//         return mid;
//     }
//     if(arr[mid]<target)
// {
//     return search(arr, mid+1, end, target);
// }

//     return search(arr, start, mid-1, target);
// }

// static int fact(int f){
//     if(f<=1){
//         return 1;
//     }
//     return f*fact(f-1);
// }

// static int add(int a){
//     if(a==0){
//         return 0;
//     }
//     int rem=a%10;
//     return rem+add(a/10);
// }

// static int product(int q){
//     if(q%10==q){
//         return q;
//     }
//     int rem=q%10;
//     return rem*add(q/10);
// }

// static int sum=0;
// static void reverse(int o){
//     if(o==0){
//         return;
//     }
//     int rem=o%10;
//     sum=sum*10+rem;
//     reverse(o/10);
// }

// static boolean Linear(int target,int[] array,int index){
//     if(index==array.length-1){
//         return false; 
//     }
//     return array[index]==target||Linear(target, array, index+1);
// }

// static ArrayList<Integer> list=new ArrayList<>();

// static void Findindex(int target,int[] array,int index){
//     if(index==array.length-1){
//         return ; 
//     }
//     if(array[index]==target){
//         list.add(index);
//     }
//         Findindex(target, array, index+1);
    
// }

// static ArrayList<Integer> fun(int[] array,int target,int index, ArrayList<Integer> list){
//     if(index==array.length){
// return list;
//     }
//     if(array[index]==target){
//         list.add(index);
//     }
//     return fun(array, target, index+1, list);

// }

// static int binary(int[] arr,int target,int start,int end){

//     if(start>end){
//         return -1;
//     }

//     int mid=start+(end-start)/2;

//     if(arr[mid]==target){
//         return mid;
//     }

//     // check for sorted left side
//     if(arr[start]<=arr[mid]){
//     if(target<=arr[mid] && target>=arr[start]){
//        return binary(arr, target, start, mid-1);
//     }
//     else{
//         return binary(arr, target, mid+1, end);
//     }
// }

// // right side 
//     if(target>=arr[mid] && target<=arr[end]){
//         return binary(arr, target, mid+1, end);
//     }
//     else{
//         return binary(arr, target, start, mid-1);
//     }
// }

// Patterns 
// static void pattern(int r,int c){
//     if(r==0){
//         return;
//     }   

//     if(c<r){
//         System.out.print("*");
//         pattern(r, c+1);
//     }
//     else{
//         System.out.println();
//         pattern(r-1, 0);
//     }
// }

// static void pattern1(int r,int c){
//     if(r==0){
//         return;
//     }   

//     if(c<r){
//         pattern1(r, c+1);
//         System.out.print("*");
//     }
//     else{
//         pattern1(r-1, 0);
//         System.out.println();
//     }
// }

// static void bubble(int[] arr,int i,int j){
//     if(i==0){
//         return;
//     }

// if(j<i){
//     if(arr[j]>arr[j+1]){
//         // swap
//         int temp=arr[j];
//         arr[j]=arr[j+1];
//         arr[j+1]=temp;
//     }
// bubble(arr, i, j+1);
// }
// else{
//     bubble(arr, i-1,0);
// }
// }

// static String skip(String str,int index){

//     if(index==str.length()){
//         return" ";
//     }   

//     char ch=str.charAt(index);

//     if(ch=='a'){
// return skip(str,index+1);
//     }   
//     else{
// return ch+skip(str,index+1);
//     }
// }

// string builder
// static void skipchar(String old,StringBuilder newStr,int index){
//     if(index==old.length()){
//         return;
//     }
    
//     char ch=old.charAt(index);

//     if(ch!='a'){
//         newStr.append(ch);
//     }
//     skipchar(old, newStr, index+1);
// }

static String removeA(String rit){
    if(rit.isEmpty()){
        return " ";
    }

    char ch=rit.charAt(0);

    if(ch=='a'){
        return removeA(rit.substring(1));
    }
    else{   
        return ch+removeA(rit.substring(1));
    }
}

static String removeapple(String meow){
    if(meow.isEmpty()){
        return " ";
    }


    if(meow.startsWith("apple")){
        return removeapple(meow.substring(5));
    }
    else{
        return meow.charAt(0) + removeapple(meow.substring(1));
    }
}
    // subsequence
    static void subseq(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
char ch=up.charAt(0);

subseq(p+ch, up.substring(1));
subseq(p, up.substring(1));        
    }

        static void subarr(String n,String o,ArrayList<String> list){
        if(o.isEmpty()){
            list.add(n);
            return;
        }
char ch=o.charAt(0);

subarr(n+ch, o.substring(1),list);
subarr(n, o.substring(1),list);        
    }

    // static void subset(int[] arr,List<List<Integer>> ans){
    //     for(int num: arr){
    //         int size=ans.size();
    //     }
    //         for(int i=0;i<size;i++){
    //             List<Integer> internal=new ArrayList<>();
    //         }
    // }
}



