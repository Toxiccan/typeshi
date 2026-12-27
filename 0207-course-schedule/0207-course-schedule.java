class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i < numCourses;i++)
        {
            adj.add(new ArrayList<>());

        }
        for(int[] pair : prerequisites)
        {
            adj.get(pair[1]).add(pair[0]);
        }
        int indegree[] = new int [numCourses];
        for(int i = 0;i < numCourses;i++)
        {
            for(int neighbour:adj.get(i))
            {
                indegree[neighbour]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i < numCourses;i++)
        {
            if(indegree[i] == 0)
            {
                q.add(i);
            }
        }
        int count = 0;
        while(!q.isEmpty())
        {
            int node = q.poll();
            count++;
            for(int neighbour: adj.get(node))
            {
                indegree[neighbour]--;
                if(indegree[neighbour] == 0)
                {
                    q.add(neighbour);
                }
            }
        }
        if(count == numCourses)
        {
            return true;
        }
        return false;
    }
}