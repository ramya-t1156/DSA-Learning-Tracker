/*
 * Problem: Missing Number
 * Problem Link: http://leetcode.com/problems/missing-number/description/
 *
 * Approach: XOR
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int missingNumber(int[] nums) {
        int requiredXor = 0;
        int currXor = 0;
        for(int i = 0;i<nums.length;i++){
            currXor ^= nums[i];
            requiredXor ^= (i+1);
        }
        return requiredXor^currXor;
    }
}

// Approach 2 : sum of n natural numbers
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int requiredSum = (n*(n+1))/2;
        int currSum = 0;
        for(int i = 0;i<n;i++){
            currSum += nums[i];
        }
        return requiredSum-currSum;
    }
}
