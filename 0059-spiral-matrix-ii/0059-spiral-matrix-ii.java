class Solution {
    public int[][] generateMatrix(int n) {
        int[][] ans = new int[n][n];
        int num = 1;

        int colStart = 0;
        int colEnd = n - 1;

        int rowStart = 0;
        int rowEnd = n - 1;

        while (colStart <= colEnd && rowStart <= rowEnd) {

            // Left to right
            for (int i = colStart; i <= colEnd; i++) {
                ans[rowStart][i] = num++;
            }
            rowStart++;

            // Top to bottom
            for (int i = rowStart; i <= rowEnd; i++) {
                ans[i][colEnd] = num++;
            }
            colEnd--;

            // Right to left
            if (rowStart <= rowEnd) {
                for (int i = colEnd; i >= colStart; i--) {
                    ans[rowEnd][i] = num++;
                }
                rowEnd--;
            }

            // Bottom to top
            if (colStart <= colEnd) {
                for (int i = rowEnd; i >= rowStart; i--) {
                    ans[i][colStart] = num++;
                }
                colStart++;
            }
        }

        return ans;
    }
}