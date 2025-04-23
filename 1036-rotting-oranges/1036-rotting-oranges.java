class Solution {
    class Pair{
        int i;
        int j;
        int t;
        Pair(int x, int y, int z){
            i = x;
            j = y;
            t = z;
        }
    }
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if(m==1 && n==1){
            if(grid[m-1][n-1] == 0){
                return 0;
            }
        }

        Queue<Pair> q = new LinkedList<>();
        int countOrange = 0;
        for(int i = 0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 2){
                    Pair p = new Pair(i, j, 0);
                    q.add(p);
                }
                if(grid[i][j] == 1){
                    countOrange++;
                }
            }
        }

        if(countOrange == 0 ){
            return 0;
        }

        if(q.isEmpty()){
            return -1;
        }
        
        int ans = -1;
        while(q.size() > 0){
            Pair rem = q.remove();
            int crow = rem.i;
            int ccol = rem.j;
            int ctime = rem.t;
            ans = ctime;

            if(crow-1>=0 && grid[crow-1][ccol] == 1){
                q.add(new Pair(crow-1, ccol, ctime+1));
                grid[crow-1][ccol] = 2;
            }

            if(ccol-1>=0 && grid[crow][ccol-1] == 1){
                q.add(new Pair(crow, ccol-1, ctime+1));
                grid[crow][ccol-1] = 2;
            }

            if(crow+1 < m && grid[crow+1][ccol] == 1){
                q.add(new Pair(crow+1, ccol, ctime+1));
                grid[crow+1][ccol] = 2;
            }

            if(ccol+1 < n && grid[crow][ccol+1] == 1){
                q.add(new Pair(crow, ccol+1, ctime+1));
                grid[crow][ccol+1] = 2;
            }

        }

        for(int i = 0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    return -1;
                    
                }
            }
        }




        return ans;
        
    }
}