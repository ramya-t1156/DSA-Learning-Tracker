/*
 * Problem: Remove Duplicates from Sorted Array
 * Problem Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 0;
        for(int i = 1;i<nums.length;i++){
            if(nums[i]!=nums[k]){
                nums[++k] = nums[i];
            }
        }
        return k+1;
    }
}
