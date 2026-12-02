/*
 * Problem: Intersection of Two Sorted Arrays
 * Problem Link: https://www.geeksforgeeks.org/problems/intersection-of-two-sorted-array-1587115620/1
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    static ArrayList<Integer> intersection(int arr1[], int arr2[]) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0 , j = 0;
        int n = arr1.length , m = arr2.length;
        while(i<n && j<m){
            if(arr1[i]==arr2[j]){
                res.add(arr1[i]);
                i++;
                j++;
            }
            else if(arr1[i]<arr2[j]){
                i++;
            }
            else{
                j++;
            }
            while(i>0 && i<n && arr1[i]==arr1[i-1]) i++;
            while(j>0 && j<m && arr2[j]==arr2[j-1]) j++;
        }    
        return res;
    }
}
