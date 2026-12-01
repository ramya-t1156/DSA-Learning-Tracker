/*
 * Problem: Search an Element in an Array
 * Problem Link: https://www.geeksforgeeks.org/problems/search-an-element-in-an-array-1587115621/1
 *
 * Approach:
 * - Perform a linear search by traversing the array.
 * - Compare each element with the target element.
 * - If the target is found, return its index; otherwise, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int search(int arr[], int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }
}
