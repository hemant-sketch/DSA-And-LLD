import java.util.*;

class Solution {

    public boolean isCycle(int V, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[V];

        // Handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (dfs(i, -1, vis, adj)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(int node, int parent,
                        boolean[] vis,
                        ArrayList<ArrayList<Integer>> adj) {

        vis[node] = true;

        for (int neighbor : adj.get(node)) {

            if (!vis[neighbor]) {

                if (dfs(neighbor, node, vis, adj)) {
                    return true;
                }

            } else if (neighbor != parent) {
                return true;
            }
        }

        return false;
    }
}
