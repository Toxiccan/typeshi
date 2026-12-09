class Solution {
    public boolean isBipartite(int[][] graph)
    {
        int v = graph.length;
        int[] colored = new int[v];
        Arrays.fill(colored,-1);
        for(int i = 0;i < v;i++)
        {
            if(colored[i] == -1)
            {
                colored[i] = 0;
                if(!dfs(graph,colored,i))
                {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int[][] graph,int[] colored,int node)
    {
        
        for(int neighbour : graph[node])
        {
            if(colored[neighbour] == -1)
            {
                colored[neighbour] = 1 - colored[node];
                if(!dfs(graph,colored,neighbour))
                {
                    return false;
                }
            }
            if(colored[neighbour] == colored[node])
            {
                return false;
            }
        }
        return true;
    }
}