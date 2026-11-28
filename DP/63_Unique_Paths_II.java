class Solution {
    int m, n;
    int dp[][] = new int[102][102];
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        m = obstacleGrid.length; 
        n = obstacleGrid[0].length;

        for(int ele[]: dp)
        Arrays.fill(ele, -1);

        return solve(0, 0, obstacleGrid);
    }
    int solve(int i, int j, int[][] grid)
    {
        if(i>=m || j>=n || i<0 || j<0 || grid[i][j] == 1)
        return 0;
        if(i == m-1 && j == n-1)
        return 1;

        if(dp[i][j] != -1)
        return dp[i][j];

        int right = 0, down = 0;
        right = solve(i, j+1, grid);
        down = solve(i+1, j, grid);

        return dp[i][j] = right + down;
    }
}
