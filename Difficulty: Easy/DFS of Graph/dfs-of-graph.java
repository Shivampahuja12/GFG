class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean[] vis = new boolean[adj.size()];
        vis[0] = true;
        ArrayList<Integer> list = new ArrayList<>();
        dfsOnGraph(0, vis, list, adj);
        return list;
    }
    public void dfsOnGraph(int node, boolean[] vis, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> adj){
        // marking current node as visited
        vis[node] = true;
        list.add(node);
        for (int i=0; i<adj.get(node).size(); i++){
            if (!vis[adj.get(node).get(i)]){
                dfsOnGraph(adj.get(node).get(i), vis, list, adj);
            }
        }
    }
}