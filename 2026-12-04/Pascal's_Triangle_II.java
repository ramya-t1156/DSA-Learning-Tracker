/*
 * Problem: Pascal's Triangle II
 * Problem Link: https://leetcode.com/problems/pascals-triangle-ii/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();
        res.add(1);

        // 3/1 , 3*2/1*2 , 3*2*1/1*2*3
        long val = 1;
        for(int i = 0;i<rowIndex;i++){
            val = val*(rowIndex-i);
            val /= (i+1);
            res.add((int)val);
        }
        return res;
    }
}
