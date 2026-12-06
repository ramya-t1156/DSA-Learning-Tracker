/*
 * Problem: Two Sum
 * Problem Link: https://leetcode.com/problems/two-sum/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i], i);
        }

        for(int i = 0;i<nums.length-1;i++){
            int req = target-nums[i];

            if(map.containsKey(req) && map.get(req)>i){
                res[0] = i;
                res[1] = map.get(req);
                break;
            }
        }

        return res;
    }
}
