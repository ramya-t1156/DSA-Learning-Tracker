/*
 * Problem: Leaders in an Array
 * Problem Link: https://www.geeksforgeeks.org/problems/leaders-in-an-array-1587115620/1
 *
 * Approach:
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        ArrayList<Integer> res = new ArrayList<>();
        int rightMax = arr[arr.length-1];
        for(int i = arr.length-1;i>=0;i--){
            if(arr[i]>=rightMax){
                res.add(0,arr[i]);
                rightMax = arr[i];
            }
        }
        return res;
    }
}
