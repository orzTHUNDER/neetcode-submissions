class Solution {

    /*
        1). One connected component
        2). Acyclic
    */

    List<Integer>[] adj;
    boolean[] vis;

    boolean dfsWithCycleDetection(int node, int parent) {

        vis[node] = true;

        boolean bool = true;

        for(int nei: adj[node]) {

            if(vis[nei]) {
                if(parent != nei)
                    return false;
            }

            if(!vis[nei])
                bool &= dfsWithCycleDetection(nei, node);

        }

        return bool;
        
    }

    public boolean validTree(int n, int[][] edges) {

        adj = new ArrayList[n];
        vis = new boolean[n];

        for(int i = 0; i < n; i++) 
            adj[i] = new ArrayList<>();

        for(int[] edge: edges) {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        if(!dfsWithCycleDetection(0, 0))
            return false;

        for(int i = 0; i < n; i++) {
            if(!vis[i])
                return false;
        }

        return true;
        
    }
}
