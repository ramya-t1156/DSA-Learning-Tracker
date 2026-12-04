/*
 * Problem: Spiral Matrix
 * Problem Link: https://leetcode.com/problems/spiral-matrix/description/
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int n = matrix.length , m = matrix[0].length;

        int top = 0 , down = n-1 , l = 0 , r = m-1;

        while(top<=down && l<=r){
            
            for(int j = l; j<=r; j++){
                res.add(matrix[top][j]);
            }
            top++;

            for(int i = top; i<=down; i++){
                res.add(matrix[i][r]);
            }
            r--;

            if(top<=down){
                for(int j = r; j>=l; j--){
                    res.add(matrix[down][j]);
                }
                down--;
            }

            if(l<=r){
                for(int i = down; i>=top ; i--){
                    res.add(matrix[i][l]);
                }
                l++;
            }
        }
        return res;
    }
}
