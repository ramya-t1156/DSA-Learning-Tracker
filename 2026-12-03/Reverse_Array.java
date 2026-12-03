/*
 * Problem: Reverse Array
 * Problem Link: https://www.geeksforgeeks.org/problems/reverse-an-array/1
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int l = 0 , r = arr.length-1;
        while(l<r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}
