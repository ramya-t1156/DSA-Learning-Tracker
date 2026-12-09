/*
 * Problem: 3Sum
 * Problem Link: https://leetcode.com/problems/3sum/description/
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n^2)
 */

class Solution1 {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> res = new HashSet<>();

        int n = nums.length;
        for(int i = 0;i<n-2;i++){
            int l = i+1 , r = n-1;

            int req = -nums[i];
            while(l<=r){
                if(l!=r && nums[l]+nums[r]==req){
                    res.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    l++;
                    r--;
                }
                else if(nums[l]+nums[r]<req){
                    l++;
                }
                else{
                    r--;
                }
            }
        }

        return new ArrayList<>(res);
    }
}

/*
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */

class Solution2 {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        int n = nums.length;
        for(int i = 0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int l = i+1 , r = n-1;

            int req = -nums[i];
            while(l<=r){
                if(l!=r && nums[l]+nums[r]==req){
                    res.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    l++;
                    r--;
                    while(l<r && nums[l]==nums[l-1]) l++;
                    while(r<n-1 && r>l && nums[r]==nums[r+1]) r--;
                }
                else if(nums[l]+nums[r]<req){
                    l++;
                }
                else{
                    r--;
                }
            }
        }

        return res;
    }
}
