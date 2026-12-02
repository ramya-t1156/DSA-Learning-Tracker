/*
 * Problem: Union of 2 Sorted Arrays
 * Problem Link: https://www.geeksforgeeks.org/problems/union-of-two-sorted-arrays-1587115621/1
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0 , j = 0;
        int n = a.length , m = b.length;
        while(i<n && j<m){
            if(a[i]==b[j]){
                res.add(a[i]);
                i++;
                j++;
            }
            else if(a[i]<b[j]){
                res.add(a[i]);
                i++;
            }
            else{
                res.add(b[j]);
                j++;
            }
            while(i>0 && i<n && a[i]==a[i-1])i++;
            while(j>0 && j<m && b[j]==b[j-1])j++;
        }
        while(i<n){
            res.add(a[i++]);
            while(i>0 && i<n && a[i]==a[i-1])i++;
        }
        while(j<m){
            res.add(b[j++]);
            while(j>0 && j<m && b[j]==b[j-1])j++;
        }
        return res;
    }
}
