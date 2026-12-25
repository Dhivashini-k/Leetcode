class Solution {
    public int minFallingPathSum(int[][] matrix) {

        int n = matrix.length;
        int[][] dp = new int[n][n];
        //Setting first row
        for(int i = 0; i < n; i++) {
            dp[0][i] = matrix[0][i];
        }

        for(int i = 1; i < n; i++) {
            for(int j = 0; j < n; j++) {

                //Calculating possible path for the current element
                int up = dp[i - 1][j];
                int right = (j < n - 1) ? dp[i - 1][j + 1] : Integer.MAX_VALUE;
                int left = (j > 0) ? dp[i - 1][j - 1] : Integer.MAX_VALUE;

                dp[i][j] = matrix[i][j] + Math.min(up , Math.min(left , right));
            }
        }

        int result = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){
            result = Math.min(result, dp[n - 1][i]);
        }

        return result;
    }
}