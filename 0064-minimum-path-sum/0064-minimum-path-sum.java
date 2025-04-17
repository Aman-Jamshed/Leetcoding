class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n= grid[0].length;

        int[][] dp = new int[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                dp[i][j] = -1;
            }
        }

        return helper(grid, m-1, n-1, dp);
        
    }

    public int helper(int[][] grid,int m, int n, int[][] dp){
        if(m<0 || n<0){
            return Integer.MAX_VALUE;
        }
        if(m ==0 && n==0){
            return grid[0][0];
        }

        if(dp[m][n] != -1){
            return dp[m][n];
        }

        int x = helper(grid, m-1, n, dp);
        int y = helper(grid, m, n-1, dp);

        dp[m][n] = Math.min(x, y) + grid[m][n];
        return Math.min(x, y) + grid[m][n];
    }
}