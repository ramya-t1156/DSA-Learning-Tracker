/*
 * Problem: Pascal's Triangle III
 * Problem Link: https://takeuforward.org/practice/dsa/pascals-triangle-iii
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n)-temp , O(n^2)-res
 */

class Solution {
    public List<Integer> nthRow(int n){
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(1);
        long val = 1;
        for(int i = 0;i<n;i++){
            val = val*(n-i);
            val /= (i+1);
            temp.add((int)val);
        }
        return temp;
    }
    public List<List<Integer>> pascalTriangleIII(int n) {
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 1;i<=n;i++){
            res.add(nthRow(i-1));
        }
        return res;
    }
}
