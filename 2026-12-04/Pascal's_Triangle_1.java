/*
 * Problem: Pascal's Triangle
 * Problem Link: https://leetcode.com/problems/pascals-triangle/description/
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n^2)
 */

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();

        res.add(new ArrayList<>(Arrays.asList(1)));
        if(numRows == 1){
            return res;
        }

        for(int i = 1;i<numRows;i++){
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(1);
            int n = res.size();
            for(int j = 1;j<n;j++){
                temp.add(res.get(n-1).get(j)+res.get(n-1).get(j-1));
            }
            temp.add(1);
            res.add(temp);
        }

        return res;
    }
}
