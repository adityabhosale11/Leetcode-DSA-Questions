class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        // Check if reshaping is possible
        if (m * n != r * c) {
            return mat;
        }

        int[][] ans = new int[r][c];
        int index = 0;

        // Traverse the original matrix
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Store element in the new matrix
                ans[index / c][index % c] = mat[i][j];
                index++;
            }
        }

        return ans;
    }
}