public class sorting {
// Bubble sort
// sabse bhaari element ko end m le aata hai
// pair wise swap
public static void main(String[] args){
    // int arr[] = {7,8,3,1,2};
//     for(int i=0;i<arr.length-1;i++){
//         for(int j=0;j<arr.length-i-1;j++){
//             if(arr[j]>arr[j+1]){
//                 // swap
//                 int temp=arr[j];
//                 arr[j]=arr[j+1];
//                 arr[j+1]=temp;
//             }
// }
// }
//     for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
// }

// Selection sort
// one swap per iteration
// first ko pivot element ko sahi jagah le aata hai
// for(int i=0;i<arr.length-1;i++){
//     int smallest=i;
//     // second loop will run from i+1 to end
//     for(int j=i+1;j<arr.length;j++){
//         if(arr[j]<arr[smallest]){
//             smallest=j;
//         }
//     }
//     // swap
//     int temp=arr[smallest];
//     arr[smallest]=arr[i];
//     arr[i]=temp;
// }    for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
// }

// Insertion sort
// first sort till index number 0 then 1 then 2 then 3(basically 0 to i)
// i<arr.length-1 because if i=4 then j=5 hence out of bound
// int arr[]={4,5,1,2,3};    
// for(int i=0;i<arr.length-1;i++){
//         for(int j=i+1;j>0;j--){
//             if(arr[j]<arr[j-1]){
//                 int temp=arr[j];
//                 arr[j]=arr[j-1];
//                 arr[j-1]=temp;
//             }
//             else{
//                 break;
//             }
//         }
//     }
//          for (int  k= 0; k < arr.length; k++) {
//             System.out.print(arr[k] + " ");
// }

// CYCLIC sort
// when numbers given from range 1 to N use cyclic sort
// check swap moveee
// int arr[]={3,5,2,1,4};
// int i=0;
// while(i<arr.length){
//     int correct=arr[i]-1;
//     if(arr[i]!=arr[correct]){
//         int temp = arr[i];
//                 arr[i] = arr[correct];
//                 arr[correct] = temp;;
//     }
//     else{ i++;} 
// }for (int num : arr) {
//             System.out.print(num + " ");

//         }


    }
}