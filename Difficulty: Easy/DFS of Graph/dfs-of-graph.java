class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> list = new ArrayList<>();
        boolean[] vis = new boolean[adj.size()];
        vis[0] = true;
        dfsG(0, vis, list, adj);
        return list;
    }
    
    public void dfsG(int node, boolean[] vis, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> adj){
        vis[node] = true;
        list.add(node);
        for (int i=0; i<adj.get(node).size(); i++){
            if (!vis[adj.get(node).get(i)]){
                dfsG(adj.get(node).get(i), vis, list, adj);
            }
        }
    }
}