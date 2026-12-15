// Recursion + Memoization approach 

class Solution {
    int dp[][];
    public int minFallingPathSum(int[][] matrix) {
        
        int n = matrix.length;
        dp = new int[n+2][n+2];
        for(int i = 0; i<dp.length; i++)
        Arrays.fill(dp[i], Integer.MIN_VALUE);

        int min = Integer.MAX_VALUE;
        for(int i = 0; i<matrix.length; i++)
        {
            int sum = solve(0, i, matrix);
            min = Math.min(min, sum);
        }
        return min;
    }
    int solve(int i, int j, int [][] matrix)
    {
        int n = matrix.length;

        if(i >= n || j >= n || i < 0 || j < 0)
        return 100000;
        
        if(i == n-1)
        return matrix[i][j];

        if(dp[i][j] != Integer.MIN_VALUE)
        return dp[i][j];
        
        int down = 0, leftD = 0, rightD = 0;
        down = matrix[i][j] + solve(i+1, j, matrix);
        leftD = matrix[i][j] + solve(i+1, j-1, matrix);
        rightD = matrix[i][j] + solve(i+1, j+1, matrix);

        return dp[i][j] = Math.min(down, Math.min(leftD, rightD));
    }
}
