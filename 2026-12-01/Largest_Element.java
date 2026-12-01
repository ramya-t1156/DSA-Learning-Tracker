/*
 * Problem: Largest in Array
 * Problem Link: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1
 *
 * Approach:
 * create and initialize variable largest with Integer.MAX_VALUE
 * compare largest with all array elements
 * if the element is greater than the largest update largest
 * return largest
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public static int largest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest) largest = arr[i]; 
        }
        return largest;
    }
}



