class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v = adj.size();
        boolean[] vis = new boolean[v];
        boolean[] pathvis = new boolean[v];
        for (int i=0; i<v; i++){
            if (!vis[i]){
                if(dfs(adj, i, vis, pathvis)){
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean dfs(ArrayList<ArrayList<Integer>> adj, int i, boolean[] vis, boolean[] pathvis){
        vis[i] = true;
        pathvis[i] = true;
        for (int it: adj.get(i)){
            if (!vis[it]){
                if(dfs(adj, it, vis, pathvis)){
                    return true;
                }
            } else if (pathvis[it]){
                return true;
            }
        }
        pathvis[i] = false;
        return false;
    }
}