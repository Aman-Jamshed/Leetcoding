class Solution {
    // MEMOIZATION (n^4 TC)
    Integer[][][][] dp;
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        dp = new Integer[n][n][n][n];


        int ans = cp(grid, 0, 0, 0, 0);
         if(ans < 0 ){
            return 0;
        }else{
            return ans;
        }

        
    }
    int cp(int[][] grid, int r1, int c1, int r2, int c2){
        if(r1 >= grid.length || c1 >= grid[0].length || r2 >= grid.length || c2 >= grid[0].length ){
            return Integer.MIN_VALUE;
        }
        if(r1 == grid.length-1 && c1 == grid[0].length-1 ){
            return grid[r1][c1];
        }
        if(grid[r1][c1] == -1 || grid[r2][c2] == -1){
            return Integer.MIN_VALUE;
        }



       if(dp[r1][c1][r2][c2] != null){
          return dp[r1][c1][r2][c2];
       }

        int x = cp(grid, r1, c1+1, r2, c2+1);
        int y = cp(grid, r1, c1+1, r2+1, c2);
        int z = cp(grid, r1+1, c1, r2, c2+1);
        int w = cp(grid, r1+1, c1, r2+1, c2);

        int ans = Math.max(Math.max(x, y), Math.max(z,w));

        int contri = 0;
        if(r1==r2 && c1==c2){
            contri = grid[r1][c1];
        }else{
            contri = grid[r1][c1] + grid[r2][c2];
        }

        dp[r1][c1][r2][c2] = ans + contri;
        return ans + contri;
    }
}