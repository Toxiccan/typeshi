class Solution {
    public int findCircleNum(int[][] isConnected)
    {
        int provinces = 0;
        int m = isConnected.length;
        boolean visited[] = new boolean[m];
        for(int i = 0;i < visited.length;i++)
        {
            if(visited[i] != true)
            {
                provinces++;
                dfs(isConnected,i,visited);
            }
        }
        return provinces;
    }

    void dfs(int[][] isConnected,int node,boolean[] visited)
    {
        visited[node] = true;
        for(int j = 0;j < isConnected.length;j++)
        {
            if((isConnected[node][j] == 1) && (visited[j] == false))
            {
                dfs(isConnected,j,visited);
            }
        }

    }
}