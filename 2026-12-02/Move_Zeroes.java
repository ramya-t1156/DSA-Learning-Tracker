/*
 * Problem: Move Zeroes
 * Problem Link: https://leetcode.com/problems/move-zeroes/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void moveZeroes(int[] nums) {
        int last = -1;
        if(nums.length<2) return;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[++last] = nums[i];
            }
        }
        for(int i = last+1;i<nums.length;i++){
            nums[i] = 0;
        }
    }
}
