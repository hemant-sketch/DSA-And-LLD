public class Main {

    static class Pair {
        int node;
        int parent;

        Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    static boolean bfs(int src, boolean[] vis, ArrayList<ArrayList<Integer>> adj) {

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(src, -1));
        vis[src] = true;

        while (!q.isEmpty()) {

            Pair curr = q.poll();

            int node = curr.node;
            int parent = curr.parent;

            for (int neighbor : adj.get(node)) {
                if (!vis[neighbor]) {
                    vis[neighbor] = true;
                    q.add(new Pair(neighbor, node));
                }
                else if (neighbor != parent) {
                    return true;
                }
            }
        }

        return false;
    }

    static boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj) {

        boolean[] vis = new boolean[V];

        // Handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (bfs(i, vis, adj)) {
                    return true;
                }
            }
        }

        return false;
    }
}
