public class searching {
    public static void main(String[] args) {
        // linear search 
        // int arr[] = {18, 12, 9, 14, 77, 50};

        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] == 14) {
        //         System.out.println("Element found at index: " + i);
        //         break; // exit after finding the element
        //     }
        //      else {
        //         // System.out.println("Element not found at index: " + i);
        //     }   
        // }

        // Minimum
        // int min=arr[0];
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] < min) {
        //         min = arr[i];
        //     }
        // }System.out.println("Minimum element is: " + min);
        
    //     String str="Ritwik";
    //     char target='t';
    //     if(str.length()==0){
    //         System.out.println("String is empty");
    //     }
    //     for (int i = 0; i < str.length(); i++) {
    //         if (str.charAt(i) == target) {
    //             System.out.println("String found at "+i);
    //         }
    //         else{
    //         }
    // }

    // Search in 2D array
    // int [][] array={
    //     {23, 4, 1},
    //     {18, 12, 3,9},
    //     {78,99,34,56},
    //     {18,22}
    //     };
    //     int target=34;
    //     for(int i = 0; i < array.length; i++) {
    //         for (int j = 0; j < array[i].length; j++) {
    //             if (array[i][j] == target) {
    //                 System.out.println("Element found at: [" + i + "][" + j + "]");
    //             }
    //         }
    //     }
    //     int max=array[0][0];
    //       for(int i = 0; i < array.length; i++) {
    //         for (int j = 0; j < array[i].length; j++) {
    //             if (array[i][j]>max) {
    //                 max=array[i][j];
    //             }     
                
    //         }
    //     }
    //            System.out.println("Maximum element is: " + max);    
    
    // Binary Search
// Sorted array
    // int arr[]={2,4,9,12,14,18,19};
    // int target=18;
    // int start=0;
    // int end=arr.length-1;
    // // while(start<end){
    //     int mid=start+(end-start)/2;
    //     if(arr[mid]==target){
    //         System.out.println("Element found at index: " + mid);
        // }
    //     else if(arr[mid]<target){
    //         start=mid+1;
    //     }
    //     else{
    //         end=mid-1;
    //     }

// Agnostic Binary Search
// where we can check whether the sorted array is in ascending or descending order
        // int[] arr = {-1, 0, 4, 6, 8, 18}; // Can also try descending order
        // int target = 18;

        // int start = 0;
        // int end = arr.length - 1;

        // boolean isAscending = arr[start] < arr[end];

        // while (start <= end) {
        //     int mid = start + (end - start) / 2;

        //     if (arr[mid] == target) {
        //         System.out.println("Element found at index: " + mid);
        //         return;
        //     }

        //     if (isAscending) {
        //         if (target < arr[mid]) {
        //             end = mid - 1;
        //         } else {
        //             start = mid + 1;
        //         }
        //     } else {
        //         if (target > arr[mid]) {
        //             end = mid - 1;
        //         } else {
        //             start = mid + 1;
        //         }
        //     }
        // }

        // System.out.println("Element not found.");

        // searching in 2D array
        // if the array is sorted row wise using bs
        // int matrix[][]={
        //     {10,20,30,40},
        //     {15,25,35,45},
        //     {28,29,37,49},
        //     {33,34,38,50}
        // };
        // int target=37;
        // int r=0;
        // int c=matrix.length-1;

        // while(r<matrix.length && c>=0){
        //     if(target==matrix[r][c]){
        //         System.out.println("("+r+","+c+")");
        //     }
        //     if(target>matrix[r][c]){
        //         r++;
        //     }
        //     else{
        //         c--;
        //     }
        // }
// If the array is number wisee
int arr[][]={
    {1,2,3,4},
    {5,6,7,8},
    {9,10,11,12},
    {13,14,15,16}
};
    }
}
