class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean visited[][] = new boolean[m][n];
        for(int i = 0;i < m;i++)
        {
            for(int j = 0;j < n;j++)
            {
                if(visited[i][j] != true && grid[i][j] == '1')
                {
                    count++;
                    bfs(i,j,grid,visited);
                }
            }
        }
        return count;
    }

    void bfs(int i,int j,char[][] grid,boolean visited[][])
    {
        int m = grid.length;
        int n = grid[0].length;
        visited[i][j] = true;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{i,j});

        while(!queue.isEmpty())
        {
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];

            int[] dr = {-1,1,0,0};
            int[] dc = {0,0,1,-1};

            for(int k = 0;k < 4;k++)
            {
                int nrow = row + dr[k];
                int ncol = col + dc[k];

                if(nrow >= 0 && nrow < m && ncol >= 0 && ncol < n && grid[nrow][ncol] == '1' && visited[nrow][ncol] != true)
                {
                    visited[nrow][ncol] = true;
                    queue.offer(new int[]{nrow,ncol});
                }
            }
        }

    }
}