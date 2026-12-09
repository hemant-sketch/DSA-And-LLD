import java.util.*;

class Solution {

    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {

        boolean[] vis = new boolean[V];
        boolean[] pathVis = new boolean[V];

        // Handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (dfs(i, vis, pathVis, adj)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(int node,
                        boolean[] vis,
                        boolean[] pathVis,
                        ArrayList<ArrayList<Integer>> adj) {

        vis[node] = true;
        pathVis[node] = true;

        for (int neighbor : adj.get(node)) {

            if (!vis[neighbor]) {

                if (dfs(neighbor, vis, pathVis, adj)) {
                    return true;
                }

            } else if (pathVis[neighbor]) {
                return true;
            }
        }

        pathVis[node] = false;

        return false;
    }
}
