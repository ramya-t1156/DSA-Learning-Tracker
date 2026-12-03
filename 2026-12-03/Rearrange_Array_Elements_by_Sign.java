/*
 * Problem: Rearrange Array Elements by Sign
 * Problem Link: https://leetcode.com/problems/rearrange-array-elements-by-sign/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int pos = 0 , neg = 1 , n = nums.length;
        int[] res = new int[n];
        for(int i = 0;i<n;i++){
            if(nums[i]>0){
                res[pos] = nums[i];
                pos += 2;
            }
            else{
                res[neg] = nums[i];
                neg += 2;
            }
        }
        return res;
    }
}
