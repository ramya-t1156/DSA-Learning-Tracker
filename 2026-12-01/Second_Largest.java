/*
 * Problem: Second Largest
 * Problem Link: https://www.geeksforgeeks.org/problems/second-largest3735/1
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int getSecondLargest(int[] arr) {
        int largest = arr[0];
        int secondLargest = -1;
        
        for(int i = 1;i<arr.length;i++){
            if(arr[i]>largest){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i]<largest && arr[i]>secondLargest){
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }
}
