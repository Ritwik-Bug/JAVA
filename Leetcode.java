
import java.util.*;
public class Leetcode {
    public static void main(String[] args) {
        // 1295
    // https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
        // optimizedd O(n)
        // n>9 n<=10 n>100
        // cuz 9 se aagey saare 2 digits h do even
        // and 99 is the last 2 digit number
        // so before 100
        // n>999 n<10000
        // 999 is the last 3 digit number
        // so greater than 999 and less than 10000
        // so between 999 and 10000 even honge
    //     class Solution {
    // public int findNumbers(int[] nums) {
    //     int ans=0;
    //     for(int i:nums){
    //         if((i>9 && i<100) || (i>999 && i<10000) ||  i==100000){
    //             ans=ans+1;
    //         }
    //     }
    //     return ans;
    // }

    // 1672
    // https://leetcode.com/problems/richest-customer-wealth/description/
//     int ans=Integer.MIN_VALUE;
//     int arr[][]={
//         {1,2,3},
//         {3,2,1}
//     };
//     for(int i=0;i<arr.length;i++){
//         // when we start a new coloumn take a new sum for that row
//         int sum=0;
//         for(int j=0;j<arr[i].length;j++){
//             sum+=arr[i][j];
//         }
//         if(sum>ans){
//             ans=sum;
//         }
// }   
// System.out.println(ans); // 6

// 744
// https://leetcode.com/problems/find-smallest-letter-greater-than-target/
// char[] letters={'c','d','f','j'};
// // Binary Search
// int start=0;
// int end=letters.length-1;
// int target='a';
// while(start<=end){
//             int mid=start+(end-start)/2;
//             if(target<letters[mid]){
//                 end=mid-1;
//             }
//             else{
//                 start=mid+1;
//             }
//         }
//         System.out.println("Next greatest letter: " + letters[start % letters.length]); 

// 34
// https:leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/description/
// find the position of an element in an ifinite sorted array
// without using the array.length
// int[] arr={2,3,5,6,7,8,10,11,12,15,20,23,30};
// int target=23;
// int start=0;
// int end=1;
// while(target>arr[end]){
//     int newstart=end+1;
//     // double the box value
//     // end=previous end+sizeofbox*2
//     end=end+(end-start+1)*2;
//     start=newstart;
// }
// while(start<=end){
//             int mid=start+(end-start)/2;
//             if(target<arr[mid]){
//                 end=mid-1;
//             }
//             else{
//                 start=mid+1;
//             }
//             System.out.println(mid);
//         }   

// 852 and 162
// same answer
// https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
// while(start<=end){
//             int mid=start+(end-start)/2;
//             if(arr[mid]>arr[mid+1]){
//                end=mid;
//             }
//             else{
//                 start=mid+1;
//             }
//         }return start;  


// 1095
// https://leetcode.com/problems/find-in-mountain-array/description/


// 33
// https://leetcode.com/problems/search-in-rotated-sorted-array/description/

// 268
// https://leetcode.com/problems/missing-number/description/
//   class Solution {
//     public int missingNumber(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i];
//     if(nums[i]<nums.length && nums[i]!=nums[nums[i]]){
//         int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;;
//     }
//     else{ i++;}
//         }
//         for(int j=0;j<nums.length;j++){
//             if(nums[j]!=j){
//                 return j;
//             }
//         }
//         return nums.length;
        
//     }
// }

// 448
// https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
// class Solution {
//     public List<Integer> findDisappearedNumbers(int[] nums) {
//         int i = 0;

//         // Cyclic sort: place each number at index nums[i] - 1
//         while (i < nums.length) {
//             int correct = nums[i] - 1;

//             if (nums[i] != nums[correct]) {
//                 // Swap nums[i] and nums[correct]
//                 int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;
//             } else {
//                 i++;
//             }
//         }

//         // After sorting, collect indices where value != index + 1
//         List<Integer> result = new ArrayList<>();
//         for (int j = 0; j < nums.length; j++) {
//             if (nums[j] != j + 1) {
//                 result.add(j + 1); // j+1 is the missing number
//             }
//         }

//         return result;
//     }
// }

// 287
// https://leetcode.com/problems/find-the-duplicate-number/description/
// first cyclic sortttt
//class Solution {
//     public int findDuplicate(int[] nums) {
//         int i = 0;
        
//         // Cyclic sort to place each number at its correct index
//         while (i < nums.length) {
//             int correct = nums[i] - 1;
            
//             if (nums[i] != nums[correct]) {
//                 // Swap nums[i] with nums[correct]
//                 int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;
//             } else {
//                 i++;
//             }
//         }

//         // After sorting, the duplicate will be at the wrong position
//         for (int j = 0; j < nums.length; j++) {
//             if (nums[j] != j + 1) {
//                 return nums[j];
//             }
//         }

//         return -1; // Default (should not happen if input guarantees a duplicate)
//     }
// }

// 442
// https://leetcode.com/problems/find-all-duplicates-in-an-array/description/

// 645
// https://leetcode.com/problems/set-mismatch/
// class Solution {
//     public int[] findErrorNums(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i]-1;
//     if( nums[i]!=nums[correct]){
//         int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;;
//     }
//     else{ i++;}
//         }
//         for(int j=0;j<nums.length;j++){
//             if(nums[j]!=j+1){
//                 return new int[]{nums[j], j+1};
//             }
//         }
//        return new int[]{-1, -1};
        
//     }
// }

// 41
// https://leetcode.com/problems/first-missing-positive/description/
// class Solution {
//     public int firstMissingPositive(int[] nums) {
//         int i=0;
//         while(i<nums.length){
//             int correct=nums[i]-1;
//     if( nums[i]>0 && nums[i]<=nums.length && nums[i]!=nums[correct]){
//         int temp = nums[i];
//                 nums[i] = nums[correct];
//                 nums[correct] = temp;;
//     }
//     else{ i++;}
//         }
//         for(int j=0;j<nums.length;j++){
//             if(nums[j]!=j+1){
//                 return j+1;
//             }
//         }
//        return nums.length+1;

// 1342
// https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
// class Solution {
//     public int numberOfSteps(int num) {
//         int count=0;
//         while(num>0){
//         if(num==0){
//             return count;
//         }
//         if(num%2==0){
//             num/=2;
//         }
//         else{
//             num=num-1;
//         }
//         count++;}
//         return count;
//     }
// }
    }
}


