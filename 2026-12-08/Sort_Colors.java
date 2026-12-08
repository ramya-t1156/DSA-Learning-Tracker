/*
 * Problem: Sort Colors
 * Problem Link: https://leetcode.com/problems/sort-colors/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public void sortColors(int[] nums) {
        int countZeros = 0 , countOnes = 0 , countTwos = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                countZeros++;
            }
            else if(nums[i] == 1){
                countOnes++;
            }
            else{
                countTwos++;
            }
        }

        int k = 0;
        while(k < countZeros){
            nums[k++] = 0;
        }

        while(k < countZeros+countOnes){
            nums[k++] = 1;
        }

        while(k < nums.length){
            nums[k++] = 2;
        }
    }
}
