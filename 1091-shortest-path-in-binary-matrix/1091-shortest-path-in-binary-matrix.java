class tuple {
    int first, second, third;
    tuple(int _f, int _s, int _t){
        first = _f;
        second = _s;
        third = _t;
    }
}
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0]== 1) return -1;
        if(n==1 && grid[0][0]==0) return 1;

        Queue<tuple> q = new LinkedList<>();
        int[][] dist = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                dist[i][j] = (int) (1e9);
            }
        }

        dist[0][0] = 1;
        q.add(new tuple(1, 0, 0));
        int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] dc = {0, 1, 1, 1, 0, -1, -1, -1};

        while(!q.isEmpty()){
            tuple it = q.peek();
            q.remove();
            int dis = it.first;
            int r = it.second;
            int c = it.third;

            for(int i=0; i<8; i++){
                int newr = r + dr[i];
                int newc = c + dc[i];

                if(newr >=0 && newr<n && newc>=0 && newc<n && grid[newr][newc]==0 && 1+dis<dist[newr][newc]){
                    dist[newr][newc]= 1+dis;
                    if(newr==n-1 && newc==n-1){
                        return 1+dis;
                    }
                    q.add(new tuple(1+dis, newr, newc));
                }
            }
        }

        return -1;
    }
}