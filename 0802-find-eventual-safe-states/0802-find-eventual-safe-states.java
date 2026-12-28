class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int indegree[] = new int[graph.length];
        List<List<Integer>> adj = new ArrayList<>();
        List<Integer> ans = new ArrayList<>(); 
        for(int i = 0;i < graph.length;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i < graph.length;i++)
        {
            for(int neighbour : graph[i])
            {
                adj.get(neighbour).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i < indegree.length;i++)
        {
            if(indegree[i] == 0)
            {
                q.add(i);
            }
        }
        while(!q.isEmpty())
        {
            int node = q.poll();
            ans.add(node);
            for(int neighbour : adj.get(node))
            {
                indegree[neighbour]--;
                if(indegree[neighbour] == 0)
                {
                    q.add(neighbour);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}