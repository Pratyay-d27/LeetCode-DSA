class Solution {
    int m, n;
    int dp[][] = new int[202][202];
    public int minPathSum(int[][] grid) {
        m = grid.length; 
        n = grid[0].length;

        for(int ele[]: dp)
        Arrays.fill(ele, -1);

        return solve(0, 0, grid);
    }
    int solve(int i, int j, int[][] grid)
    {
        if(i>=m || j>=n || i<0 || j<0)
        return 1000000; // not returning max Integer value so as to avoid overflow 
        
        if(i == m-1 && j == n-1)
        return grid[i][j];

        if(dp[i][j] != -1)
        return dp[i][j];

        int right = 0, down = 0;
        right = grid[i][j] + solve(i, j+1, grid);
        down = grid[i][j] + solve(i+1, j, grid);

        return dp[i][j] = Math.min(right, down);
    }
}
