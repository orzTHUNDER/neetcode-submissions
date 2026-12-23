class Solution {
    
    int n;
    List<Integer>[] adj;
    boolean[] vis;

    void dfs(int node) {
        
        vis[node] = true;
        
        for(int nei: adj[node]) {
            if(!vis[nei])
                dfs(nei);
        }
    } 

    public int countComponents(int n, int[][] edges) {

        this.n = n;
        adj = new ArrayList[n];
        vis = new boolean[n];

        for(int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for(int[] edge: edges) {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        int cnt = 0;
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                cnt++;
                dfs(i);
            }
        }

        return cnt;
    }
}
