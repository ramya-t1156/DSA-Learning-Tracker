/*
 * Problem: Rotate Array by One
 * Problem Link: https://www.geeksforgeeks.org/problems/cyclically-rotate-an-array-by-one2614/1
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void rotate(int[] arr) {
        int n = arr.length;
        int temp = arr[n-1];
        
        for(int i = n-1;i>0;i--){
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
    }
}
